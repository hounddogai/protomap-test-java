package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedExposureRecordNameLengthRule rule = new CappedExposureRecordNameLengthRule(86400);
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
