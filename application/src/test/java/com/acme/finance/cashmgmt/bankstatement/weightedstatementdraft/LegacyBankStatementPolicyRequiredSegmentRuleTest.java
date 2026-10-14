package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        LegacyBankStatementPolicyRequiredSegmentRule rule = new LegacyBankStatementPolicyRequiredSegmentRule("legacy bank statement policy needs an entry");
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
