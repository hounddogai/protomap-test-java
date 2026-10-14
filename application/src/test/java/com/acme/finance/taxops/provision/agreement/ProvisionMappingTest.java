package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionMappingTest {
    @Test
    void startsInIdle() {
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        assertEquals(ProvisionMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        try {
            item.moveTo(ProvisionMappingStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionMappingStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        item.setStatus(ProvisionMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionMappingStatus.IDLE), "move");
    }
}
