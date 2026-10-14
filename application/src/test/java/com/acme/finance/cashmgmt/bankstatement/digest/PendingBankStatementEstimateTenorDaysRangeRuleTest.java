package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PendingBankStatementEstimateTenorDaysRangeRule rule = new PendingBankStatementEstimateTenorDaysRangeRule(16, 1000);
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
