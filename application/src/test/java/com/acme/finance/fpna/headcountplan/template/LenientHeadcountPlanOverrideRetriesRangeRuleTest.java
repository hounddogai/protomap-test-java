package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        LenientHeadcountPlanOverrideRetriesRangeRule rule = new LenientHeadcountPlanOverrideRetriesRangeRule(120, 86400);
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
