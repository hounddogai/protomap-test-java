package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralGroupRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        DeferralGroupRequiredEntityCodeRule rule = new DeferralGroupRequiredEntityCodeRule("deferral group needs a value");
        DeferralGroup item = DeferralGroups.newDeferralGroup("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
