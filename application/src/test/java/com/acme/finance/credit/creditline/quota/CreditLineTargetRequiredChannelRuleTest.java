package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTargetRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CreditLineTargetRequiredChannelRule rule = new CreditLineTargetRequiredChannelRule("credit line target needs an entry");
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
