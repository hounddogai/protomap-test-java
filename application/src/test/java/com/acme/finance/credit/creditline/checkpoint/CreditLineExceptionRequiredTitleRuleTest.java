package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineExceptionRequiredTitleRule rule = new CreditLineExceptionRequiredTitleRule("credit line exception needs this field");
        CreditLineException item = CreditLineExceptions.newCreditLineException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
