package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachWindowTest {
    @Test
    void startsInOpen() {
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("code-862", "title-230");
        assertEquals(PolicyBreachWindowStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("code-862", "title-230");
        try {
            item.moveTo(PolicyBreachWindowStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachWindowStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("code-862", "title-230");
        item.setStatus(PolicyBreachWindowStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachWindowStatus.OPEN), "move");
    }
}
