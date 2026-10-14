package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundGroupRequiredCodeRule rule = new FundGroupRequiredCodeRule("fund group needs a value");
        FundGroup item = FundGroups.newFundGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
