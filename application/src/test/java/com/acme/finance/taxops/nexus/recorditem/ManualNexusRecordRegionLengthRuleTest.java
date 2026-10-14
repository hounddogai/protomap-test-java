package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualNexusRecordRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ManualNexusRecordRegionLengthRule rule = new ManualNexusRecordRegionLengthRule(86400);
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("x", "y");
        item.setRegion("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
