package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestTest {
    @Test
    void startsInIdle() {
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        assertEquals(LenientCollateralDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        try {
            item.moveTo(LenientCollateralDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCollateralDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        item.setStatus(LenientCollateralDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCollateralDigestStatus.IDLE), "move");
    }
}
