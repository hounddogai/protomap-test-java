package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractBaselineExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ContractBaselineExposureRangeRule rule = new ContractBaselineExposureRangeRule(1.6, 3845.6);
        ContractBaseline item = ContractBaselines.newContractBaseline("x", "y");
        item.setExposure(3847.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
