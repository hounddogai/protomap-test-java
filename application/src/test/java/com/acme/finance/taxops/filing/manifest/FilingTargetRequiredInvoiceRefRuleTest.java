package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTargetRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        FilingTargetRequiredInvoiceRefRule rule = new FilingTargetRequiredInvoiceRefRule("filing target needs a value");
        FilingTarget item = FilingTargets.newFilingTarget("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
