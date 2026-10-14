package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationTemplateRequiredCodeRule rule = new AmortizationTemplateRequiredCodeRule("amortization template needs this field");
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
