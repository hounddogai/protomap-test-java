package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalFilingSnapshotRequiredCodeRule rule = new RegionalFilingSnapshotRequiredCodeRule("regional filing snapshot needs this field");
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
