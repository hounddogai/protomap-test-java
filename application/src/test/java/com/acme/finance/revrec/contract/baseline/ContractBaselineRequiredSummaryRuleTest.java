package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBaselineRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ContractBaselineRequiredSummaryRule rule = new ContractBaselineRequiredSummaryRule("contract baseline needs a value");
        ContractBaseline item = ContractBaselines.newContractBaseline("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
