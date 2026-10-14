package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        AmortizationTemplateExternalRefLengthRule rule = new AmortizationTemplateExternalRefLengthRule(120);
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("x", "y");
        item.setExternalRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
