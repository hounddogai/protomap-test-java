package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTemplateStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        FilingTemplateStartsAtRangeRule rule = new FilingTemplateStartsAtRangeRule(80, 3600);
        FilingTemplate item = FilingTemplates.newFilingTemplate("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
