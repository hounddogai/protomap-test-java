package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReceiptVarianceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientReceiptVarianceRequiredNameRule rule = new LenientReceiptVarianceRequiredNameRule("lenient receipt variance needs an entry");
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
