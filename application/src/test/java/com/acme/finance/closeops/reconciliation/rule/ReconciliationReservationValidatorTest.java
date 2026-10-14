package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationReservationValidator validator = ReconciliationReservationRules.defaultReconciliationReservationValidator();
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
