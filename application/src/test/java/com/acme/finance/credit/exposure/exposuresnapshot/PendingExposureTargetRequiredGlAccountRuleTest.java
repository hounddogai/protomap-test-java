package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingExposureTargetRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        PendingExposureTargetRequiredGlAccountRule rule = new PendingExposureTargetRequiredGlAccountRule("pending exposure target needs an entry");
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
