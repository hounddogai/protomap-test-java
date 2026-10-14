package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideTest {
    @Test
    void startsInCreated() {
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("code-42", "label-924");
        assertEquals(WeightedPaymentScheduleOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("code-42", "label-924");
        try {
            item.moveTo(WeightedPaymentScheduleOverrideStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPaymentScheduleOverrideStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("code-42", "label-924");
        item.setStatus(WeightedPaymentScheduleOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPaymentScheduleOverrideStatus.CREATED), "move");
    }
}
