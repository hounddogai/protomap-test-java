package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CreditLineRequestTitleLengthRule rule = new CreditLineRequestTitleLengthRule(16);
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
