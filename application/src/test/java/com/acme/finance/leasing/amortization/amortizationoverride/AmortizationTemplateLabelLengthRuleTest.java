package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AmortizationTemplateLabelLengthRule rule = new AmortizationTemplateLabelLengthRule(80);
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
