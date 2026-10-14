package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDriverRuleTest {
    @Test
    void startsInProposed() {
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        assertEquals(PendingDriverRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        try {
            item.moveTo(PendingDriverRuleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDriverRuleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        item.setStatus(PendingDriverRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDriverRuleStatus.PROPOSED), "move");
    }
}
