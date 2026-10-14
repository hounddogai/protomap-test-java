package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundGroupRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FallbackFundGroupRequiredCurrencyRule rule = new FallbackFundGroupRequiredCurrencyRule("fallback fund group needs an entry");
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
