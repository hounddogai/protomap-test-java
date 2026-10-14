package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        StrictAttestationNoticeStartsAtRangeRule rule = new StrictAttestationNoticeStartsAtRangeRule(3600, 86400);
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
