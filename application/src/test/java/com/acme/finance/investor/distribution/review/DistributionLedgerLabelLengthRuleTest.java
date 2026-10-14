package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionLedgerLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DistributionLedgerLabelLengthRule rule = new DistributionLedgerLabelLengthRule(86400);
        DistributionLedger item = DistributionLedgers.newDistributionLedger("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
