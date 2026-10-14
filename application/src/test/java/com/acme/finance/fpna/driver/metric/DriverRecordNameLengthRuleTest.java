package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DriverRecordNameLengthRule rule = new DriverRecordNameLengthRule(16);
        DriverRecord item = DriverRecords.newDriverRecord("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
