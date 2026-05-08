package com.camel.clinic.processor.appointment;

import com.camel.clinic.repository.PatientProfileRepository;
import com.camel.clinic.service.appointment.AppointmentServiceImp;
import com.camel.clinic.util.JwtUtil;
import com.camel.clinic.util.SecuritiesUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component("appointmentListPatientProcessor")
@AllArgsConstructor
@Slf4j
public class AppointmentListPatientProcessor implements Processor {
    private final AppointmentServiceImp serviceImp;
    private final PatientProfileRepository patientProfileRepository;
    private final JwtUtil jwtUtil;

    @Override
    public void process(Exchange exchange) {
        Map<String, Object> queryParams = exchange.getIn().getHeaders();

        SecuritiesUtils.injectPatientProfileId(queryParams, exchange, jwtUtil, patientProfileRepository);

        exchange.getMessage().setBody(serviceImp.list(queryParams));
    }
}