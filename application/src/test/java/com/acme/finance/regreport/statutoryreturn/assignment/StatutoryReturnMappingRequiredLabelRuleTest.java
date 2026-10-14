package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StatutoryReturnMappingRequiredLabelRule rule = new StatutoryReturnMappingRequiredLabelRule("statutory return mapping needs an entry");
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
