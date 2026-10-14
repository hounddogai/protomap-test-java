package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDeferralGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalDeferralGroupRequiredCodeRule rule = new GlobalDeferralGroupRequiredCodeRule("global deferral group needs an entry");
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
