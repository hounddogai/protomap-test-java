package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionOverrideTest {
    @Test
    void startsInDraft() {
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("code-584", "name-111");
        assertEquals(ProvisionOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("code-584", "name-111");
        try {
            item.moveTo(ProvisionOverrideStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionOverrideStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("code-584", "name-111");
        item.setStatus(ProvisionOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionOverrideStatus.DRAFT), "move");
    }
}
