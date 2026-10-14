package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementVarianceSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BankStatementVarianceSegmentLengthRule rule = new BankStatementVarianceSegmentLengthRule(255);
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
