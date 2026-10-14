package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierTest {
    @Test
    void startsInProposed() {
        FilingTier item = FilingTiers.newFilingTier("code-435", "name-369");
        assertEquals(FilingTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingTier item = FilingTiers.newFilingTier("code-435", "name-369");
        try {
            item.moveTo(FilingTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingTier item = FilingTiers.newFilingTier("code-435", "name-369");
        item.setStatus(FilingTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingTierStatus.PROPOSED), "move");
    }
}
