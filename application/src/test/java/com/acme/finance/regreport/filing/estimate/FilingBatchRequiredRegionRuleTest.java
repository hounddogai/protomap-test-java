package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingBatchRequiredRegionRule rule = new FilingBatchRequiredRegionRule("filing batch needs an entry");
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
