package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalContractSummaryCodeLengthRule rule = new GlobalContractSummaryCodeLengthRule(16);
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
