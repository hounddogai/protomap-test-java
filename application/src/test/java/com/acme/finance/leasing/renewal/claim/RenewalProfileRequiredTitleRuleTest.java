package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalProfileRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RenewalProfileRequiredTitleRule rule = new RenewalProfileRequiredTitleRule("renewal profile needs a value");
        RenewalProfile item = RenewalProfiles.newRenewalProfile("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
