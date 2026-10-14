package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        WeightedCreditLineManifestCurrencyLengthRule rule = new WeightedCreditLineManifestCurrencyLengthRule(86400);
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("x", "y");
        item.setCurrency("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
