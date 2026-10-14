package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineTierCodeLengthRule rule = new CreditLineTierCodeLengthRule(86400);
        CreditLineTier item = CreditLineTiers.newCreditLineTier("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
