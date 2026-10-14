package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BillingForecastRequiredTitleRule rule = new BillingForecastRequiredTitleRule("billing forecast needs a value");
        BillingForecast item = BillingForecasts.newBillingForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
