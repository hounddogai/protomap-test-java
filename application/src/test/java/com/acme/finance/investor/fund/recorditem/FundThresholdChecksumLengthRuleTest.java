package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundThresholdChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        FundThresholdChecksumLengthRule rule = new FundThresholdChecksumLengthRule(80);
        FundThreshold item = FundThresholds.newFundThreshold("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
