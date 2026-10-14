package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralGroupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DeferralGroupRequiredNameRule rule = new DeferralGroupRequiredNameRule("deferral group needs an entry");
        DeferralGroup item = DeferralGroups.newDeferralGroup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
