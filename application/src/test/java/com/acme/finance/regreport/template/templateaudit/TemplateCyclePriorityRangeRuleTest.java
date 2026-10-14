package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateCyclePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        TemplateCyclePriorityRangeRule rule = new TemplateCyclePriorityRangeRule(80, 3600);
        TemplateCycle item = TemplateCycles.newTemplateCycle("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
