package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        GlobalContractSummaryCurrencyLengthRule rule = new GlobalContractSummaryCurrencyLengthRule(64);
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("x", "y");
        item.setCurrency("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
