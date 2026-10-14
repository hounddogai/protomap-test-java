package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedReceiptClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedReceiptClaimRequiredNameRule rule = new WeightedReceiptClaimRequiredNameRule("weighted receipt claim needs this field");
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
