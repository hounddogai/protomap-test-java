package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedRenewalAgreementRequiredTitleRule rule = new WeightedRenewalAgreementRequiredTitleRule("weighted renewal agreement needs an entry");
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
