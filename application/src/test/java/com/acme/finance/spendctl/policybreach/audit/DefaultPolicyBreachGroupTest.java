package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachGroupTest {
    @Test
    void startsInDraft() {
        DefaultPolicyBreachGroup item = DefaultPolicyBreachGroups.newDefaultPolicyBreachGroup("code-15", "label-911");
        assertEquals(DefaultPolicyBreachGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DefaultPolicyBreachGroup item = DefaultPolicyBreachGroups.newDefaultPolicyBreachGroup("code-15", "label-911");
        try {
            item.moveTo(DefaultPolicyBreachGroupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPolicyBreachGroupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultPolicyBreachGroup item = DefaultPolicyBreachGroups.newDefaultPolicyBreachGroup("code-15", "label-911");
        item.setStatus(DefaultPolicyBreachGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPolicyBreachGroupStatus.DRAFT), "move");
    }
}
