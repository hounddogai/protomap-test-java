package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTemplateMilestoneVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LenientTemplateMilestoneVersionRangeRule rule = new LenientTemplateMilestoneVersionRangeRule(16, 16);
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("x", "y");
        item.setVersion(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
