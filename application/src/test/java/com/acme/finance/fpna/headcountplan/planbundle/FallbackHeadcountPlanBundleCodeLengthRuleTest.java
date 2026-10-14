package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackHeadcountPlanBundleCodeLengthRule rule = new FallbackHeadcountPlanBundleCodeLengthRule(1000);
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
