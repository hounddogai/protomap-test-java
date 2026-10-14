package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        DefaultVendorSpendGroupRequiredInvoiceRefRule rule = new DefaultVendorSpendGroupRequiredInvoiceRefRule("default vendor spend group needs a value");
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
