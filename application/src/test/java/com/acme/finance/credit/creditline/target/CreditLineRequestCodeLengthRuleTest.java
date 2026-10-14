package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineRequestCodeLengthRule rule = new CreditLineRequestCodeLengthRule(1000);
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
