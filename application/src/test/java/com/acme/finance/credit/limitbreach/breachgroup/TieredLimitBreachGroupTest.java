package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupTest {
    @Test
    void startsInIdle() {
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("code-530", "label-177");
        assertEquals(TieredLimitBreachGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("code-530", "label-177");
        try {
            item.moveTo(TieredLimitBreachGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredLimitBreachGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("code-530", "label-177");
        item.setStatus(TieredLimitBreachGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredLimitBreachGroupStatus.IDLE), "move");
    }
}
