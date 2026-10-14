package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalTemplateTierNameLengthRule rule = new RegionalTemplateTierNameLengthRule(64);
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
