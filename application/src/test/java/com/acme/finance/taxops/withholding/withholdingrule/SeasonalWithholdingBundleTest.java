package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleTest {
    @Test
    void startsInIdle() {
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("code-599", "title-643");
        assertEquals(SeasonalWithholdingBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("code-599", "title-643");
        try {
            item.moveTo(SeasonalWithholdingBundleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalWithholdingBundleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("code-599", "title-643");
        item.setStatus(SeasonalWithholdingBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalWithholdingBundleStatus.IDLE), "move");
    }
}
