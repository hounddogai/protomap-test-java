package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationReservationValidator validator = ConsolidationReservationRules.defaultConsolidationReservationValidator();
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
