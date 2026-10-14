package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractMilestoneBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ContractMilestoneBatchSizeRangeRule rule = new ContractMilestoneBatchSizeRangeRule(80, 255);
        ContractMilestone item = ContractMilestones.newContractMilestone("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
