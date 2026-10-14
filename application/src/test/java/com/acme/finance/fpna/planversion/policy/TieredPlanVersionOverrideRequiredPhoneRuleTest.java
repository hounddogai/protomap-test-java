package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        TieredPlanVersionOverrideRequiredPhoneRule rule = new TieredPlanVersionOverrideRequiredPhoneRule("tiered plan version override needs a value");
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
