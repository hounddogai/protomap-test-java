package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAccrualDigestRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ScheduledAccrualDigestRequiredLedgerCodeRule rule = new ScheduledAccrualDigestRequiredLedgerCodeRule("scheduled accrual digest needs a value");
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
