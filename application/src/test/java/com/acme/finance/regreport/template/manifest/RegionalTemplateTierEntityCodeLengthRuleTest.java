package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        RegionalTemplateTierEntityCodeLengthRule rule = new RegionalTemplateTierEntityCodeLengthRule(3600);
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
