package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedVarianceItemInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CappedVarianceItemInvoiceRefLengthRule rule = new CappedVarianceItemInvoiceRefLengthRule(86400);
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("x", "y");
        item.setInvoiceRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
