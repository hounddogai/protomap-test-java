package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ManualCollateralSegmentRequiredInvoiceRefRule rule = new ManualCollateralSegmentRequiredInvoiceRefRule("manual collateral segment needs an entry");
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
