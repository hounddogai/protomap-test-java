package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileTest {
    @Test
    void startsInCreated() {
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("code-160", "label-871");
        assertEquals(TieredProvisionProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("code-160", "label-871");
        try {
            item.moveTo(TieredProvisionProfileStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredProvisionProfileStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("code-160", "label-871");
        item.setStatus(TieredProvisionProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredProvisionProfileStatus.CREATED), "move");
    }
}
