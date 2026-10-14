package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierTest {
    @Test
    void startsInProposed() {
        FilingTier item = FilingTiers.newFilingTier("code-74", "name-346");
        assertEquals(FilingTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingTier item = FilingTiers.newFilingTier("code-74", "name-346");
        try {
            item.moveTo(FilingTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingTier item = FilingTiers.newFilingTier("code-74", "name-346");
        item.setStatus(FilingTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingTierStatus.PROPOSED), "move");
    }
}
