package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalProvisionWindowNameLengthRule rule = new GlobalProvisionWindowNameLengthRule(1000);
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
