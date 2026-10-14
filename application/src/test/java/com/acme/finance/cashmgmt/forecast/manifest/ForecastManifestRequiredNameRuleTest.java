package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ForecastManifestRequiredNameRule rule = new ForecastManifestRequiredNameRule("forecast manifest needs this field");
        ForecastManifest item = ForecastManifests.newForecastManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
