package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionThresholdTest {
    @Test
    void startsInCreated() {
        ProvisionThreshold item = ProvisionThresholds.newProvisionThreshold("code-430", "name-743");
        assertEquals(ProvisionThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ProvisionThreshold item = ProvisionThresholds.newProvisionThreshold("code-430", "name-743");
        try {
            item.moveTo(ProvisionThresholdStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionThresholdStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ProvisionThreshold item = ProvisionThresholds.newProvisionThreshold("code-430", "name-743");
        item.setStatus(ProvisionThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionThresholdStatus.CREATED), "move");
    }
}
