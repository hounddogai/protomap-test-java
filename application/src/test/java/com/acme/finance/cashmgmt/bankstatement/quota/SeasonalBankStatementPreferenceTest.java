package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalBankStatementPreferenceTest {
    @Test
    void startsInDraft() {
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        assertEquals(SeasonalBankStatementPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        try {
            item.moveTo(SeasonalBankStatementPreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalBankStatementPreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        item.setStatus(SeasonalBankStatementPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalBankStatementPreferenceStatus.DRAFT), "move");
    }
}
