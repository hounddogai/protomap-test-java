package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemTest {
    @Test
    void startsInDraft() {
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("code-683", "title-204");
        assertEquals(HeadcountPlanItemStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("code-683", "title-204");
        try {
            item.moveTo(HeadcountPlanItemStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanItemStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("code-683", "title-204");
        item.setStatus(HeadcountPlanItemStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanItemStatus.DRAFT), "move");
    }
}
