package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementScheduleCodeLengthRule rule = new BankStatementScheduleCodeLengthRule(32);
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
