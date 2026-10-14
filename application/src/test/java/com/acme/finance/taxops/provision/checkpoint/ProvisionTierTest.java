package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionTierTest {
    @Test
    void startsInCreated() {
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        assertEquals(ProvisionTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        try {
            item.moveTo(ProvisionTierStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionTierStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        item.setStatus(ProvisionTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionTierStatus.CREATED), "move");
    }
}
