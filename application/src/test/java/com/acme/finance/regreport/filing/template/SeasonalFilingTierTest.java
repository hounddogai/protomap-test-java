package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierTest {
    @Test
    void startsInDraft() {
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("code-882", "label-394");
        assertEquals(SeasonalFilingTierStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("code-882", "label-394");
        try {
            item.moveTo(SeasonalFilingTierStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingTierStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("code-882", "label-394");
        item.setStatus(SeasonalFilingTierStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingTierStatus.DRAFT), "move");
    }
}
