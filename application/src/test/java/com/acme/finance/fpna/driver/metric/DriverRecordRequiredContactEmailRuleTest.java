package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRecordRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        DriverRecordRequiredContactEmailRule rule = new DriverRecordRequiredContactEmailRule("driver record needs this field");
        DriverRecord item = DriverRecords.newDriverRecord("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
