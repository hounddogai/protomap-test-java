package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        GlobalContractSummaryPhoneLengthRule rule = new GlobalContractSummaryPhoneLengthRule(32);
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("x", "y");
        item.setPhone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
