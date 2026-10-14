package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusSegmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        NexusSegmentRequiredInvoiceRefRule rule = new NexusSegmentRequiredInvoiceRefRule("nexus segment needs an entry");
        NexusSegment item = NexusSegments.newNexusSegment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
