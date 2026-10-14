package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CreditLineSummaryRequiredNameRule rule = new CreditLineSummaryRequiredNameRule("credit line summary needs a value");
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
