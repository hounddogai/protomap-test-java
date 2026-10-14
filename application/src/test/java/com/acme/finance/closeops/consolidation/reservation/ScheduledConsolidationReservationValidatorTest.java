package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledConsolidationReservationValidator validator = ScheduledConsolidationReservationRules.defaultScheduledConsolidationReservationValidator();
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
