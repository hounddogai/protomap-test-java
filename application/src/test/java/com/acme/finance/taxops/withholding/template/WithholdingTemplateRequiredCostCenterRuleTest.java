package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingTemplateRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        WithholdingTemplateRequiredCostCenterRule rule = new WithholdingTemplateRequiredCostCenterRule("withholding template needs this field");
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
