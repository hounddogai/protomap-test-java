package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionEstimateTest {
    @Test
    void startsInIdle() {
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        assertEquals(ProvisionEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        try {
            item.moveTo(ProvisionEstimateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionEstimateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        item.setStatus(ProvisionEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionEstimateStatus.IDLE), "move");
    }
}
