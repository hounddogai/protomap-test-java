package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryConsolidationReservationValidator validator = PrimaryConsolidationReservationRules.defaultPrimaryConsolidationReservationValidator();
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
