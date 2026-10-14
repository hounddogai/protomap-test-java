package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingBatchRequiredCodeRule rule = new FilingBatchRequiredCodeRule("filing batch needs an entry");
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
