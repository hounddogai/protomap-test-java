package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachItemTest {
    @Test
    void startsInOpen() {
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("code-57", "name-452");
        assertEquals(PolicyBreachItemStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("code-57", "name-452");
        try {
            item.moveTo(PolicyBreachItemStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachItemStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("code-57", "name-452");
        item.setStatus(PolicyBreachItemStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachItemStatus.OPEN), "move");
    }
}
