package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientPolicyBreachForecastCodeLengthRule rule = new LenientPolicyBreachForecastCodeLengthRule(32);
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
