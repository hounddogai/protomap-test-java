package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundBaselineTest {
    @Test
    void startsInPlanned() {
        LegacyFundBaseline item = LegacyFundBaselines.newLegacyFundBaseline("code-267", "title-227");
        assertEquals(LegacyFundBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LegacyFundBaseline item = LegacyFundBaselines.newLegacyFundBaseline("code-267", "title-227");
        try {
            item.moveTo(LegacyFundBaselineStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyFundBaselineStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyFundBaseline item = LegacyFundBaselines.newLegacyFundBaseline("code-267", "title-227");
        item.setStatus(LegacyFundBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyFundBaselineStatus.PLANNED), "move");
    }
}
