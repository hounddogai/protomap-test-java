package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveRatingAssignmentRequiredLabelRule rule = new AdaptiveRatingAssignmentRequiredLabelRule("adaptive rating assignment needs this field");
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
