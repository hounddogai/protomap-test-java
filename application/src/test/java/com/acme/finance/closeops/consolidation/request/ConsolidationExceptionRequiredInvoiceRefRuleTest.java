package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationExceptionRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ConsolidationExceptionRequiredInvoiceRefRule rule = new ConsolidationExceptionRequiredInvoiceRefRule("consolidation exception needs an entry");
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
