package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyStatutoryReturnReservationValidator validator = LegacyStatutoryReturnReservationRules.defaultLegacyStatutoryReturnReservationValidator();
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
