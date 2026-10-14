package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationThresholdRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ConsolidationThresholdRequiredInvoiceRefRule rule = new ConsolidationThresholdRequiredInvoiceRefRule("consolidation threshold needs a value");
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
