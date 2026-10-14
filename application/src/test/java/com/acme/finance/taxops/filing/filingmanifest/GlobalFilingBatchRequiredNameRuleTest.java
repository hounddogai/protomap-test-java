package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalFilingBatchRequiredNameRule rule = new GlobalFilingBatchRequiredNameRule("global filing batch needs an entry");
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
