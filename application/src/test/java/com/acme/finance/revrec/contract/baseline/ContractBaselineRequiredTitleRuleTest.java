package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ContractBaselineRequiredTitleRule rule = new ContractBaselineRequiredTitleRule("contract baseline needs this field");
        ContractBaseline item = ContractBaselines.newContractBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
