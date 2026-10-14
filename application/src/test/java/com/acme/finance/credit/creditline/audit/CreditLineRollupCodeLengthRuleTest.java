package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineRollupCodeLengthRule rule = new CreditLineRollupCodeLengthRule(255);
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
