package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralRollupRequiredCodeRule rule = new DeferralRollupRequiredCodeRule("deferral rollup needs an entry");
        DeferralRollup item = DeferralRollups.newDeferralRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
