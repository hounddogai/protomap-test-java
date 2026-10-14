package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        GlobalFilingSnapshotRequiredPhoneRule rule = new GlobalFilingSnapshotRequiredPhoneRule("global filing snapshot needs an entry");
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
