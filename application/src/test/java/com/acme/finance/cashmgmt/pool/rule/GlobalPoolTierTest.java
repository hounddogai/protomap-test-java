package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPoolTierTest {
    @Test
    void startsInProposed() {
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        assertEquals(GlobalPoolTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        try {
            item.moveTo(GlobalPoolTierStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPoolTierStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        item.setStatus(GlobalPoolTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPoolTierStatus.PROPOSED), "move");
    }
}
