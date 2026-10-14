package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementScheduleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        BankStatementScheduleOwnerIdLengthRule rule = new BankStatementScheduleOwnerIdLengthRule(16);
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("x", "y");
        item.setOwnerId("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
