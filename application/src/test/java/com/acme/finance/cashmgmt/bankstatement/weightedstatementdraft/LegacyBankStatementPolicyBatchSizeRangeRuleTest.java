package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        LegacyBankStatementPolicyBatchSizeRangeRule rule = new LegacyBankStatementPolicyBatchSizeRangeRule(120, 120);
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
