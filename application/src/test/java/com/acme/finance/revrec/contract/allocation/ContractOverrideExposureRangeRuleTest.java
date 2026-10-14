package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractOverrideExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ContractOverrideExposureRangeRule rule = new ContractOverrideExposureRangeRule(8.1, 2182.1);
        ContractOverride item = ContractOverrides.newContractOverride("x", "y");
        item.setExposure(2183.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
