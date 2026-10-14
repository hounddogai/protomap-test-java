package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingTemplateCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        WithholdingTemplateCostCenterLengthRule rule = new WithholdingTemplateCostCenterLengthRule(1000);
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("x", "y");
        item.setCostCenter("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
