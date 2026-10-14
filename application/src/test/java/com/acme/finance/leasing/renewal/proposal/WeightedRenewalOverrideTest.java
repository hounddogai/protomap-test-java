package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideTest {
    @Test
    void startsInPlanned() {
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("code-667", "name-472");
        assertEquals(WeightedRenewalOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("code-667", "name-472");
        try {
            item.moveTo(WeightedRenewalOverrideStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRenewalOverrideStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("code-667", "name-472");
        item.setStatus(WeightedRenewalOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRenewalOverrideStatus.PLANNED), "move");
    }
}
