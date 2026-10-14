package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FundThresholdRequiredLabelRule rule = new FundThresholdRequiredLabelRule("fund threshold needs this field");
        FundThreshold item = FundThresholds.newFundThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
