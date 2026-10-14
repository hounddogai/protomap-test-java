package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedExposureRecordCodeLengthRule rule = new CappedExposureRecordCodeLengthRule(120);
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
