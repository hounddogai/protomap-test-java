package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalContractSummaryRequiredCodeRule rule = new GlobalContractSummaryRequiredCodeRule("global contract summary needs a value");
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
