package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingBankStatementEstimateRequiredCodeRule rule = new PendingBankStatementEstimateRequiredCodeRule("pending bank statement estimate needs an entry");
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
