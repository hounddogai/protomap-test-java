package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        FallbackHeadcountPlanBundleRequiredChannelRule rule = new FallbackHeadcountPlanBundleRequiredChannelRule("fallback headcount plan bundle needs an entry");
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
