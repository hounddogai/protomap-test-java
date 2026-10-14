package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionWindowRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        CappedProvisionWindowRequiredCategoryRule rule = new CappedProvisionWindowRequiredCategoryRule("capped provision window needs this field");
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
