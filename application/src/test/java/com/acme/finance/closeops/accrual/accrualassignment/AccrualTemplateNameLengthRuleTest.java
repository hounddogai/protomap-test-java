package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AccrualTemplateNameLengthRule rule = new AccrualTemplateNameLengthRule(64);
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
