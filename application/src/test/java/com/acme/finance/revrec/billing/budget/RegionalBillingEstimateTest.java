package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateTest {
    @Test
    void startsInCreated() {
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("code-239", "label-415");
        assertEquals(RegionalBillingEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("code-239", "label-415");
        try {
            item.moveTo(RegionalBillingEstimateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBillingEstimateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("code-239", "label-415");
        item.setStatus(RegionalBillingEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBillingEstimateStatus.CREATED), "move");
    }
}
