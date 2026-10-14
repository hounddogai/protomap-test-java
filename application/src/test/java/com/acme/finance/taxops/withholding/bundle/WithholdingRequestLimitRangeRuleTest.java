package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingRequestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        WithholdingRequestLimitRangeRule rule = new WithholdingRequestLimitRangeRule(120, 255);
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
