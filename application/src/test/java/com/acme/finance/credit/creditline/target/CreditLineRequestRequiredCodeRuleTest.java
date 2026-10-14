package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineRequestRequiredCodeRule rule = new CreditLineRequestRequiredCodeRule("credit line request needs a value");
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
