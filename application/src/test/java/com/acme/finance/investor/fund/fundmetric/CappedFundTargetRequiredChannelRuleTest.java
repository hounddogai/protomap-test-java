package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedFundTargetRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CappedFundTargetRequiredChannelRule rule = new CappedFundTargetRequiredChannelRule("capped fund target needs an entry");
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
