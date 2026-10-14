package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementGroupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ManualBankStatementGroupRatioRangeRule rule = new ManualBankStatementGroupRatioRangeRule(2.1, 4936.9);
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("x", "y");
        item.setRatio(4938.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
