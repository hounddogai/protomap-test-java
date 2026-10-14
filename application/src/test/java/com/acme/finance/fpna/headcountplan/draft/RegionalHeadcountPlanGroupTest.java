package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanGroupTest {
    @Test
    void startsInNew() {
        RegionalHeadcountPlanGroup item = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup("code-866", "title-194");
        assertEquals(RegionalHeadcountPlanGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        RegionalHeadcountPlanGroup item = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup("code-866", "title-194");
        try {
            item.moveTo(RegionalHeadcountPlanGroupStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalHeadcountPlanGroupStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalHeadcountPlanGroup item = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup("code-866", "title-194");
        item.setStatus(RegionalHeadcountPlanGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalHeadcountPlanGroupStatus.NEW), "move");
    }
}
