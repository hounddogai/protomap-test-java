package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationBundleApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        EliminationBundleApprovalLimitRangeRule rule = new EliminationBundleApprovalLimitRangeRule(0.5, 1020.8);
        EliminationBundle item = EliminationBundles.newEliminationBundle("x", "y");
        item.setApprovalLimit(1022.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
