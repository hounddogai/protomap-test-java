package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendGroupRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        VendorSpendGroupRequiredDescriptionRule rule = new VendorSpendGroupRequiredDescriptionRule("vendor spend group needs an entry");
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
