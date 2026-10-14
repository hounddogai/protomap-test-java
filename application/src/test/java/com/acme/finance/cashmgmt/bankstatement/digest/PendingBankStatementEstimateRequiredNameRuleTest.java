package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingBankStatementEstimateRequiredNameRule rule = new PendingBankStatementEstimateRequiredNameRule("pending bank statement estimate needs this field");
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
