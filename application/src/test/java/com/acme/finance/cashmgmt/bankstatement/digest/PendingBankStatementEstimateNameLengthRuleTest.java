package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingBankStatementEstimateNameLengthRule rule = new PendingBankStatementEstimateNameLengthRule(64);
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
