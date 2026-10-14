package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        GlobalProvisionWindowRequiredInvoiceRefRule rule = new GlobalProvisionWindowRequiredInvoiceRefRule("global provision window needs a value");
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
