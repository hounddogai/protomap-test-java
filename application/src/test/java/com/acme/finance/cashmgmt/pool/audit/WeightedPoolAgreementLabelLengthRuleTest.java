package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedPoolAgreementLabelLengthRule rule = new WeightedPoolAgreementLabelLengthRule(255);
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
