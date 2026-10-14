package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LegacyBankStatementPolicyWeightRangeRule rule = new LegacyBankStatementPolicyWeightRangeRule(6.9, 2876.3);
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("x", "y");
        item.setWeight(2877.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
