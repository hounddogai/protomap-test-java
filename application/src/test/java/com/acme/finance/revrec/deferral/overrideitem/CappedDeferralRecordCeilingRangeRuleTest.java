package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CappedDeferralRecordCeilingRangeRule rule = new CappedDeferralRecordCeilingRangeRule(8.0, 3659.4);
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("x", "y");
        item.setCeiling(3660.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
