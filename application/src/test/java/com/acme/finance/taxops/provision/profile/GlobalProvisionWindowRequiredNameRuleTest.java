package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalProvisionWindowRequiredNameRule rule = new GlobalProvisionWindowRequiredNameRule("global provision window needs an entry");
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
