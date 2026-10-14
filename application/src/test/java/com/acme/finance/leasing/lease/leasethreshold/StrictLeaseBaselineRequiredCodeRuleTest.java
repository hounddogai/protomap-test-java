package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictLeaseBaselineRequiredCodeRule rule = new StrictLeaseBaselineRequiredCodeRule("strict lease baseline needs this field");
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
