package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTemplateTest {
    @Test
    void startsInIdle() {
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("code-44", "label-964");
        assertEquals(PolicyBreachTemplateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("code-44", "label-964");
        try {
            item.moveTo(PolicyBreachTemplateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachTemplateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("code-44", "label-964");
        item.setStatus(PolicyBreachTemplateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachTemplateStatus.IDLE), "move");
    }
}
