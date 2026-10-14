package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryTest {
    @Test
    void startsInCreated() {
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("code-59", "name-403");
        assertEquals(LenientHeadcountPlanSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("code-59", "name-403");
        try {
            item.moveTo(LenientHeadcountPlanSummaryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientHeadcountPlanSummaryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("code-59", "name-403");
        item.setStatus(LenientHeadcountPlanSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientHeadcountPlanSummaryStatus.CREATED), "move");
    }
}
