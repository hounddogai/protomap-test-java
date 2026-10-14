package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CreditLineRollupNameLengthRule rule = new CreditLineRollupNameLengthRule(32);
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
