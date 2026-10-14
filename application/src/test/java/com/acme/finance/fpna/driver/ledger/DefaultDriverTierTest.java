package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDriverTierTest {
    @Test
    void startsInProposed() {
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("code-126", "label-130");
        assertEquals(DefaultDriverTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("code-126", "label-130");
        try {
            item.moveTo(DefaultDriverTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultDriverTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("code-126", "label-130");
        item.setStatus(DefaultDriverTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultDriverTierStatus.PROPOSED), "move");
    }
}
