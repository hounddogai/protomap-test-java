package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RegionalFilingSnapshotRequiredContactEmailRule rule = new RegionalFilingSnapshotRequiredContactEmailRule("regional filing snapshot needs an entry");
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
