package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionProfileCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        PlanVersionProfileCurrencyLengthRule rule = new PlanVersionProfileCurrencyLengthRule(120);
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
