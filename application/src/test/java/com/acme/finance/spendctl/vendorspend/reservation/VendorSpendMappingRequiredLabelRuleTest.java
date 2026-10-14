package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VendorSpendMappingRequiredLabelRule rule = new VendorSpendMappingRequiredLabelRule("vendor spend mapping needs a value");
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
