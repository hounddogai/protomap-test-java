package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ManualCollateralSegmentInvoiceRefLengthRule rule = new ManualCollateralSegmentInvoiceRefLengthRule(64);
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("x", "y");
        item.setInvoiceRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
