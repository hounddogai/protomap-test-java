package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanSlotTest {
    @Test
    void startsInDraft() {
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("code-351", "title-359");
        assertEquals(HeadcountPlanSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("code-351", "title-359");
        try {
            item.moveTo(HeadcountPlanSlotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanSlotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("code-351", "title-359");
        item.setStatus(HeadcountPlanSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanSlotStatus.DRAFT), "move");
    }
}
