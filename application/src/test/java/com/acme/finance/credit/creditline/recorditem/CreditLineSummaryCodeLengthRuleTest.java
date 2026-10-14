package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineSummaryCodeLengthRule rule = new CreditLineSummaryCodeLengthRule(255);
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
