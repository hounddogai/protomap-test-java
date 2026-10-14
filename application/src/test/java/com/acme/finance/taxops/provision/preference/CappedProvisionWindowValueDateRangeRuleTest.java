package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedProvisionWindowValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CappedProvisionWindowValueDateRangeRule rule = new CappedProvisionWindowValueDateRangeRule(120, 3600);
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
