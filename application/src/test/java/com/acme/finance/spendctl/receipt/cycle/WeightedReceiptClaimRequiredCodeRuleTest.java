package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedReceiptClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedReceiptClaimRequiredCodeRule rule = new WeightedReceiptClaimRequiredCodeRule("weighted receipt claim needs an entry");
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
