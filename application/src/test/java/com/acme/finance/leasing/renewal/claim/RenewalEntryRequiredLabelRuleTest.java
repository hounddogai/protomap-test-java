package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalEntryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RenewalEntryRequiredLabelRule rule = new RenewalEntryRequiredLabelRule("renewal entry needs a value");
        RenewalEntry item = RenewalEntries.newRenewalEntry("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
