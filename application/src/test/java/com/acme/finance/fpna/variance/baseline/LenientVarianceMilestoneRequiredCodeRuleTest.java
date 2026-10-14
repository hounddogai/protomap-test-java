package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientVarianceMilestoneRequiredCodeRule rule = new LenientVarianceMilestoneRequiredCodeRule("lenient variance milestone needs an entry");
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
