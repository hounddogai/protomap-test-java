package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DriverRecordRequiredNameRule rule = new DriverRecordRequiredNameRule("driver record needs this field");
        DriverRecord item = DriverRecords.newDriverRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
