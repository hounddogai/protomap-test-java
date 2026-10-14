package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryWithholdingMilestoneRequiredEntityCodeRule rule = new PrimaryWithholdingMilestoneRequiredEntityCodeRule("primary withholding milestone needs a value");
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
