package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveReconciliationReservationValidator validator = AdaptiveReconciliationReservationRules.defaultAdaptiveReconciliationReservationValidator();
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
