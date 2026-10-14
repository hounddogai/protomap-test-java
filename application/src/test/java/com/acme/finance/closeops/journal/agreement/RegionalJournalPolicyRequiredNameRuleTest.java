package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalJournalPolicyRequiredNameRule rule = new RegionalJournalPolicyRequiredNameRule("regional journal policy needs a value");
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
