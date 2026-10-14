package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastManifestRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ForecastManifestRequiredContactEmailRule rule = new ForecastManifestRequiredContactEmailRule("forecast manifest needs an entry");
        ForecastManifest item = ForecastManifests.newForecastManifest("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
