package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractProfileRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ContractProfileRateRangeRule rule = new ContractProfileRateRangeRule(10.0, 1074.0);
        ContractProfile item = ContractProfiles.newContractProfile("x", "y");
        item.setRate(1075.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
