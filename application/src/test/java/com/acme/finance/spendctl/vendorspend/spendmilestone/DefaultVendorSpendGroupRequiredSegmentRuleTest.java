package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DefaultVendorSpendGroupRequiredSegmentRule rule = new DefaultVendorSpendGroupRequiredSegmentRule("default vendor spend group needs a value");
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
