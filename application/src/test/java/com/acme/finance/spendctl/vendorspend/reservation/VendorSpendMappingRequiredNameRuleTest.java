package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        VendorSpendMappingRequiredNameRule rule = new VendorSpendMappingRequiredNameRule("vendor spend mapping needs this field");
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
