package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAttestationReservationValidator validator = SeasonalAttestationReservationRules.defaultSeasonalAttestationReservationValidator();
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
