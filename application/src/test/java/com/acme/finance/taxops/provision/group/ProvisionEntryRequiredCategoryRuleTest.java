package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEntryRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ProvisionEntryRequiredCategoryRule rule = new ProvisionEntryRequiredCategoryRule("provision entry needs an entry");
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
