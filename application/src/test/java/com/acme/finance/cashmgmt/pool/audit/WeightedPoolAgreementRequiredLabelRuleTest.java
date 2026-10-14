package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedPoolAgreementRequiredLabelRule rule = new WeightedPoolAgreementRequiredLabelRule("weighted pool agreement needs a value");
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
