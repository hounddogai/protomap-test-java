package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NavBatchRequiredLabelRule rule = new NavBatchRequiredLabelRule("nav batch needs an entry");
        NavBatch item = NavBatches.newNavBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
