package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingFundSnapshotRequiredNameRule rule = new RollingFundSnapshotRequiredNameRule("rolling fund snapshot needs an entry");
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
