package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PrimaryWithholdingMilestoneStartsAtRangeRule rule = new PrimaryWithholdingMilestoneStartsAtRangeRule(80, 80);
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
