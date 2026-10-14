package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractGroupTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ContractGroupTaxRateRangeRule rule = new ContractGroupTaxRateRangeRule(5.6, 2665.4);
        ContractGroup item = ContractGroups.newContractGroup("x", "y");
        item.setTaxRate(2666.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
