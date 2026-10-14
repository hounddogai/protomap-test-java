package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RightOfUseAgreementCapacityRangeRule rule = new RightOfUseAgreementCapacityRangeRule(120, 255);
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
