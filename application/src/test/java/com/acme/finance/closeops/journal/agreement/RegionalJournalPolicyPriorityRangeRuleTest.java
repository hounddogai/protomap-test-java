package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RegionalJournalPolicyPriorityRangeRule rule = new RegionalJournalPolicyPriorityRangeRule(16, 64);
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("x", "y");
        item.setPriority(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
