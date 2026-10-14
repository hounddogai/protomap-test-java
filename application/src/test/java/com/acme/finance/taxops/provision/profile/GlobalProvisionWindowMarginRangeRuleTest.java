package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalProvisionWindowMarginRangeRule rule = new GlobalProvisionWindowMarginRangeRule(6.9, 3331.5);
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("x", "y");
        item.setMargin(3333.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
