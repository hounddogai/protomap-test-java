package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalProvisionWindowRequiredCodeRule rule = new GlobalProvisionWindowRequiredCodeRule("global provision window needs an entry");
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
