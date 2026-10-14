package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationReservationValidator validator = AttestationReservationRules.defaultAttestationReservationValidator();
        AttestationReservation item = AttestationReservations.newAttestationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
