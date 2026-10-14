package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedRenewalAgreementRequiredCodeRule rule = new WeightedRenewalAgreementRequiredCodeRule("weighted renewal agreement needs an entry");
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
