package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSlotTest {
    @Test
    void startsInOpen() {
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("code-434", "title-753");
        assertEquals(RollingPolicyBreachSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("code-434", "title-753");
        try {
            item.moveTo(RollingPolicyBreachSlotStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPolicyBreachSlotStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("code-434", "title-753");
        item.setStatus(RollingPolicyBreachSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPolicyBreachSlotStatus.OPEN), "move");
    }
}
