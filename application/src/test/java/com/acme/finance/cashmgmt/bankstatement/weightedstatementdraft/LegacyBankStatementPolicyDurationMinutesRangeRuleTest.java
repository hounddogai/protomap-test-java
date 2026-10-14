package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        LegacyBankStatementPolicyDurationMinutesRangeRule rule = new LegacyBankStatementPolicyDurationMinutesRangeRule(64, 120);
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
