package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSpendLimitBatchTest {
    @Test
    void startsInRequested() {
        SeasonalSpendLimitBatch item = SeasonalSpendLimitBatches.newSeasonalSpendLimitBatch("code-134", "label-521");
        assertEquals(SeasonalSpendLimitBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        SeasonalSpendLimitBatch item = SeasonalSpendLimitBatches.newSeasonalSpendLimitBatch("code-134", "label-521");
        try {
            item.moveTo(SeasonalSpendLimitBatchStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalSpendLimitBatchStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalSpendLimitBatch item = SeasonalSpendLimitBatches.newSeasonalSpendLimitBatch("code-134", "label-521");
        item.setStatus(SeasonalSpendLimitBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalSpendLimitBatchStatus.REQUESTED), "move");
    }
}
