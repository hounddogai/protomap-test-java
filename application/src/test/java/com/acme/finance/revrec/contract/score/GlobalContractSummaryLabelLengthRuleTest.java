package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalContractSummaryLabelLengthRule rule = new GlobalContractSummaryLabelLengthRule(16);
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
