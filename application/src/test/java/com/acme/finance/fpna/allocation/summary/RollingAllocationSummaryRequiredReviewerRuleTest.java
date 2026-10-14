package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RollingAllocationSummaryRequiredReviewerRule rule = new RollingAllocationSummaryRequiredReviewerRule("rolling allocation summary needs this field");
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
