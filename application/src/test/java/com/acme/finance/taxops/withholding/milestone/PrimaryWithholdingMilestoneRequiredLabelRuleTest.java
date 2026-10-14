package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryWithholdingMilestoneRequiredLabelRule rule = new PrimaryWithholdingMilestoneRequiredLabelRule("primary withholding milestone needs an entry");
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
