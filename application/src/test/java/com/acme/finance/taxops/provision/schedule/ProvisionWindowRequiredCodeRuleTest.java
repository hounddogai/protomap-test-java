package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionWindowRequiredCodeRule rule = new ProvisionWindowRequiredCodeRule("provision window needs an entry");
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
