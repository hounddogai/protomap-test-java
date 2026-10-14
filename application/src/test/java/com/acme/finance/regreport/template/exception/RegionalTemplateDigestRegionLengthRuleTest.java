package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RegionalTemplateDigestRegionLengthRule rule = new RegionalTemplateDigestRegionLengthRule(80);
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
