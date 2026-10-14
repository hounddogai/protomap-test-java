package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundThresholdRequiredCodeRule rule = new FundThresholdRequiredCodeRule("fund threshold needs a value");
        FundThreshold item = FundThresholds.newFundThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
