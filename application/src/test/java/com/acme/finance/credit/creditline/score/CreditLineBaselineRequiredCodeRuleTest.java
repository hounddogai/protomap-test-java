package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineBaselineRequiredCodeRule rule = new CreditLineBaselineRequiredCodeRule("credit line baseline needs this field");
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
