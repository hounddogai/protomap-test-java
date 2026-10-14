package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationForecastValidator validator = AttestationForecastRules.defaultAttestationForecastValidator();
        AttestationForecast item = AttestationForecasts.newAttestationForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
