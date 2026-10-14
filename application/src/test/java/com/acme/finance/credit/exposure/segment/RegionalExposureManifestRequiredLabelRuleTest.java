package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalExposureManifestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalExposureManifestRequiredLabelRule rule = new RegionalExposureManifestRequiredLabelRule("regional exposure manifest needs this field");
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
