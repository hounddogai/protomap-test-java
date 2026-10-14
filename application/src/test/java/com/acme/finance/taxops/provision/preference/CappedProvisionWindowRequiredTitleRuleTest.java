package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedProvisionWindowRequiredTitleRule rule = new CappedProvisionWindowRequiredTitleRule("capped provision window needs this field");
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
