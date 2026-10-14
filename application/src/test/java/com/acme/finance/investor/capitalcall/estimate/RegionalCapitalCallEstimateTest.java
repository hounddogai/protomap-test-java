package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateTest {
    @Test
    void startsInCreated() {
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("code-357", "title-758");
        assertEquals(RegionalCapitalCallEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("code-357", "title-758");
        try {
            item.moveTo(RegionalCapitalCallEstimateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCapitalCallEstimateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("code-357", "title-758");
        item.setStatus(RegionalCapitalCallEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCapitalCallEstimateStatus.CREATED), "move");
    }
}
