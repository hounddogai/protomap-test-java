package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackFundGroupRequiredCodeRule rule = new FallbackFundGroupRequiredCodeRule("fallback fund group needs a value");
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
