package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientPolicyBreachForecastRequiredTitleRule rule = new LenientPolicyBreachForecastRequiredTitleRule("lenient policy breach forecast needs a value");
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
