package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateMappingQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        TemplateMappingQuantityRangeRule rule = new TemplateMappingQuantityRangeRule(255, 3600);
        TemplateMapping item = TemplateMappings.newTemplateMapping("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
