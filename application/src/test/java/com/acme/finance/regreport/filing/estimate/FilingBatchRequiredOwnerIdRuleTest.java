package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        FilingBatchRequiredOwnerIdRule rule = new FilingBatchRequiredOwnerIdRule("filing batch needs an entry");
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
