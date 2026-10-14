package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryWithholdingMilestoneLabelLengthRule rule = new PrimaryWithholdingMilestoneLabelLengthRule(64);
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
