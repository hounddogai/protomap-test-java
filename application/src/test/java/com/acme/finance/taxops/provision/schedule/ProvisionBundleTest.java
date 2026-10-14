package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionBundleTest {
    @Test
    void startsInPlanned() {
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        assertEquals(ProvisionBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        try {
            item.moveTo(ProvisionBundleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionBundleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        item.setStatus(ProvisionBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionBundleStatus.PLANNED), "move");
    }
}
