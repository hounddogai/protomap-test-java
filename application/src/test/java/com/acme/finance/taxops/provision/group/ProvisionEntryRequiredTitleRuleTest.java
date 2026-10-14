package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEntryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ProvisionEntryRequiredTitleRule rule = new ProvisionEntryRequiredTitleRule("provision entry needs an entry");
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
