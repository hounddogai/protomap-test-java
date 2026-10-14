package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        AdaptiveSchedulePlanPrincipalRangeRule rule = new AdaptiveSchedulePlanPrincipalRangeRule(3.8, 2430.5);
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("x", "y");
        item.setPrincipal(2432.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
