package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionTemplateCodeLengthRule rule = new CashPositionTemplateCodeLengthRule(86400);
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
