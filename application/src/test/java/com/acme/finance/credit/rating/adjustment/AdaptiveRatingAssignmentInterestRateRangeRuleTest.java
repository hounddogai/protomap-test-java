package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        AdaptiveRatingAssignmentInterestRateRangeRule rule = new AdaptiveRatingAssignmentInterestRateRangeRule(5.0, 4015.2);
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("x", "y");
        item.setInterestRate(4016.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
