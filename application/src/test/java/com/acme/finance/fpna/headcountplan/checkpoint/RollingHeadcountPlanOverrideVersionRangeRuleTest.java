package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingHeadcountPlanOverrideVersionRangeRule rule = new RollingHeadcountPlanOverrideVersionRangeRule(80, 1000);
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
