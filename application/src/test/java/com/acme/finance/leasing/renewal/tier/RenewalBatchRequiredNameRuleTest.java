package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RenewalBatchRequiredNameRule rule = new RenewalBatchRequiredNameRule("renewal batch needs an entry");
        RenewalBatch item = RenewalBatches.newRenewalBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
