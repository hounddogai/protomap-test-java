package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        AdaptiveForecastRuleRequiredContactEmailRule rule = new AdaptiveForecastRuleRequiredContactEmailRule("adaptive forecast rule needs a value");
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
