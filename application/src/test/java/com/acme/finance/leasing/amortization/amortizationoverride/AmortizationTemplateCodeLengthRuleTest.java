package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationTemplateCodeLengthRule rule = new AmortizationTemplateCodeLengthRule(255);
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
