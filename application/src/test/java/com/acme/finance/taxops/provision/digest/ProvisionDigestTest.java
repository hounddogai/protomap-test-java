package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionDigestTest {
    @Test
    void startsInNew() {
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("code-459", "name-682");
        assertEquals(ProvisionDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("code-459", "name-682");
        try {
            item.moveTo(ProvisionDigestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionDigestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("code-459", "name-682");
        item.setStatus(ProvisionDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionDigestStatus.NEW), "move");
    }
}
