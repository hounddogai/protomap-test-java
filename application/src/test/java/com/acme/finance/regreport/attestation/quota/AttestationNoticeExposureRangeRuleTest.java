package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationNoticeExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        AttestationNoticeExposureRangeRule rule = new AttestationNoticeExposureRangeRule(7.2, 3815.0);
        AttestationNotice item = AttestationNotices.newAttestationNotice("x", "y");
        item.setExposure(3816.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
