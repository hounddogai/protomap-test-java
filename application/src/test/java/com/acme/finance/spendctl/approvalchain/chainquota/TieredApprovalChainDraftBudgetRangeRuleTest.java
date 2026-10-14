package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        TieredApprovalChainDraftBudgetRangeRule rule = new TieredApprovalChainDraftBudgetRangeRule(1.7, 1853.8);
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("x", "y");
        item.setBudget(1855.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
