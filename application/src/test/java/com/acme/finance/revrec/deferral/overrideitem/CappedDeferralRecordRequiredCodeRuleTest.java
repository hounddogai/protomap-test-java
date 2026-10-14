package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedDeferralRecordRequiredCodeRule rule = new CappedDeferralRecordRequiredCodeRule("capped deferral record needs this field");
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
