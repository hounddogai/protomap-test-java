package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundThresholdRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        FundThresholdRequiredChecksumRule rule = new FundThresholdRequiredChecksumRule("fund threshold needs this field");
        FundThreshold item = FundThresholds.newFundThreshold("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
