package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractSegmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        LenientContractSegmentRequiredInvoiceRefRule rule = new LenientContractSegmentRequiredInvoiceRefRule("lenient contract segment needs an entry");
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
