package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RegionalTemplateTierExposureRangeRule rule = new RegionalTemplateTierExposureRangeRule(3.0, 2581.0);
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("x", "y");
        item.setExposure(2582.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
