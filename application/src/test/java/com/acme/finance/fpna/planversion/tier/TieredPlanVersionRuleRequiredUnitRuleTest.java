package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        TieredPlanVersionRuleRequiredUnitRule rule = new TieredPlanVersionRuleRequiredUnitRule("tiered plan version rule needs a value");
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
