package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingFundSnapshotRequiredCodeRule rule = new RollingFundSnapshotRequiredCodeRule("rolling fund snapshot needs an entry");
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
