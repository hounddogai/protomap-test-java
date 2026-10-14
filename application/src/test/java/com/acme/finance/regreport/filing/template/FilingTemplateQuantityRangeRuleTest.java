package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTemplateQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingTemplateQuantityRangeRule rule = new FilingTemplateQuantityRangeRule(64, 255);
        FilingTemplate item = FilingTemplates.newFilingTemplate("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
