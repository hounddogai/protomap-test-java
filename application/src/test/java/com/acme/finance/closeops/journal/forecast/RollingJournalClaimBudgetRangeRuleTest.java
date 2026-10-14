package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalClaimBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RollingJournalClaimBudgetRangeRule rule = new RollingJournalClaimBudgetRangeRule(8.6, 1244.2);
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("x", "y");
        item.setBudget(1245.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
