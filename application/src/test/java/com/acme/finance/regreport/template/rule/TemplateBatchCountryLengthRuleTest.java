package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateBatchCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        TemplateBatchCountryLengthRule rule = new TemplateBatchCountryLengthRule(3600);
        TemplateBatch item = TemplateBatches.newTemplateBatch("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
