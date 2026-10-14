package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitManifestTest {
    @Test
    void startsInIdle() {
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        assertEquals(SpendLimitManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        try {
            item.moveTo(SpendLimitManifestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitManifestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        item.setStatus(SpendLimitManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitManifestStatus.IDLE), "move");
    }
}
