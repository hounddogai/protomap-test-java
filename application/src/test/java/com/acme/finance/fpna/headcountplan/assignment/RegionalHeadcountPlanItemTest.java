package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanItemTest {
    @Test
    void startsInCreated() {
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        assertEquals(RegionalHeadcountPlanItemStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        try {
            item.moveTo(RegionalHeadcountPlanItemStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalHeadcountPlanItemStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        item.setStatus(RegionalHeadcountPlanItemStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalHeadcountPlanItemStatus.CREATED), "move");
    }
}
