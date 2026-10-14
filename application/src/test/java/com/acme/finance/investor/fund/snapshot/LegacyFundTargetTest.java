package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundTargetTest {
    @Test
    void startsInNew() {
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        assertEquals(LegacyFundTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        try {
            item.moveTo(LegacyFundTargetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyFundTargetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        item.setStatus(LegacyFundTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyFundTargetStatus.NEW), "move");
    }
}
