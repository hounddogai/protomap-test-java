package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavQuotaRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ScheduledNavQuotaRequiredInvoiceRefRule rule = new ScheduledNavQuotaRequiredInvoiceRefRule("scheduled nav quota needs a value");
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
