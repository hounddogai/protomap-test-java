package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        RegionalTemplateDigestRequiredRegionRule rule = new RegionalTemplateDigestRequiredRegionRule("regional template digest needs this field");
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
