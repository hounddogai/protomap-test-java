package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProfileBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CreditLineProfileBatchSizeRangeRule rule = new CreditLineProfileBatchSizeRangeRule(120, 255);
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
