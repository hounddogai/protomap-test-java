package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FundTierRequiredNameRule rule = new FundTierRequiredNameRule("fund tier needs a value");
        FundTier item = FundTiers.newFundTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
