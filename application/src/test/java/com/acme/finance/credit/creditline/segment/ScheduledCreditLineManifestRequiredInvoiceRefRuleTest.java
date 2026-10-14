package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ScheduledCreditLineManifestRequiredInvoiceRefRule rule = new ScheduledCreditLineManifestRequiredInvoiceRefRule("scheduled credit line manifest needs a value");
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
