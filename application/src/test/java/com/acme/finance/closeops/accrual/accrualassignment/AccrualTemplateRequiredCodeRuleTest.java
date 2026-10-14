package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualTemplateRequiredCodeRule rule = new AccrualTemplateRequiredCodeRule("accrual template needs this field");
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
