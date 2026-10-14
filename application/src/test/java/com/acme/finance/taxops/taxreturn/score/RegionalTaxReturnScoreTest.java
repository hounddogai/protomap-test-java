package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnScoreTest {
    @Test
    void startsInNew() {
        RegionalTaxReturnScore item = RegionalTaxReturnScores.newRegionalTaxReturnScore("code-834", "name-54");
        assertEquals(RegionalTaxReturnScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        RegionalTaxReturnScore item = RegionalTaxReturnScores.newRegionalTaxReturnScore("code-834", "name-54");
        try {
            item.moveTo(RegionalTaxReturnScoreStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalTaxReturnScoreStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalTaxReturnScore item = RegionalTaxReturnScores.newRegionalTaxReturnScore("code-834", "name-54");
        item.setStatus(RegionalTaxReturnScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalTaxReturnScoreStatus.NEW), "move");
    }
}
