package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineSummaryLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        CreditLineSummaryLocaleLengthRule rule = new CreditLineSummaryLocaleLengthRule(64);
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
