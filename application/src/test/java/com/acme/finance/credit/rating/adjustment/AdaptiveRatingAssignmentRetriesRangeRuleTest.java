package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AdaptiveRatingAssignmentRetriesRangeRule rule = new AdaptiveRatingAssignmentRetriesRangeRule(16, 16);
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("x", "y");
        item.setRetries(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
