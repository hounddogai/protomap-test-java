package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientVarianceMilestoneCodeLengthRule rule = new LenientVarianceMilestoneCodeLengthRule(64);
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
