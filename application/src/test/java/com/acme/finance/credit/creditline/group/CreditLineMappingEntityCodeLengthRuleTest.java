package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMappingEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        CreditLineMappingEntityCodeLengthRule rule = new CreditLineMappingEntityCodeLengthRule(64);
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
