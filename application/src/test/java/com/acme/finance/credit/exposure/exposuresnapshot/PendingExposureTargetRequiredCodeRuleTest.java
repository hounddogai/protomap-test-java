package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingExposureTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingExposureTargetRequiredCodeRule rule = new PendingExposureTargetRequiredCodeRule("pending exposure target needs an entry");
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
