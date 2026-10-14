package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationPreferenceTest {
    @Test
    void startsInProposed() {
        ConsolidationPreference item = ConsolidationPreferences.newConsolidationPreference("code-157", "name-861");
        assertEquals(ConsolidationPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ConsolidationPreference item = ConsolidationPreferences.newConsolidationPreference("code-157", "name-861");
        try {
            item.moveTo(ConsolidationPreferenceStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationPreferenceStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationPreference item = ConsolidationPreferences.newConsolidationPreference("code-157", "name-861");
        item.setStatus(ConsolidationPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationPreferenceStatus.PROPOSED), "move");
    }
}
