package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionVarianceTest {
    @Test
    void startsInRequested() {
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("code-678", "title-9");
        assertEquals(ProvisionVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("code-678", "title-9");
        try {
            item.moveTo(ProvisionVarianceStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionVarianceStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("code-678", "title-9");
        item.setStatus(ProvisionVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionVarianceStatus.REQUESTED), "move");
    }
}
