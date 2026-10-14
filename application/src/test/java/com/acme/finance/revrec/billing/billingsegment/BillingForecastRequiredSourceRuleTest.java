package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingForecastRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BillingForecastRequiredSourceRule rule = new BillingForecastRequiredSourceRule("billing forecast needs an entry");
        BillingForecast item = BillingForecasts.newBillingForecast("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
