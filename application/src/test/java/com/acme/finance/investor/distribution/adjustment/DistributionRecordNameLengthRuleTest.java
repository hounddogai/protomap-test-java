package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DistributionRecordNameLengthRule rule = new DistributionRecordNameLengthRule(1000);
        DistributionRecord item = DistributionRecords.newDistributionRecord("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
