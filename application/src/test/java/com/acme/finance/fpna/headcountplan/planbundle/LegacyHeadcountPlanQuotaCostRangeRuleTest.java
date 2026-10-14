package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        LegacyHeadcountPlanQuotaCostRangeRule rule = new LegacyHeadcountPlanQuotaCostRangeRule(8.7, 495.2);
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("x", "y");
        item.setCost(496.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
