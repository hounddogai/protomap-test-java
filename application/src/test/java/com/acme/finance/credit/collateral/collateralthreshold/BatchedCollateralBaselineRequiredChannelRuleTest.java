package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BatchedCollateralBaselineRequiredChannelRule rule = new BatchedCollateralBaselineRequiredChannelRule("batched collateral baseline needs a value");
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
