package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ApprovalChainScheduleLedgerCodeLengthRule rule = new ApprovalChainScheduleLedgerCodeLengthRule(1000);
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
