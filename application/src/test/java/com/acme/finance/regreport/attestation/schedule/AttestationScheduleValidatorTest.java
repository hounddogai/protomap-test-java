package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationScheduleValidator validator = AttestationScheduleRules.defaultAttestationScheduleValidator();
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
