package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ApprovalChainScheduleRequiredLedgerCodeRule rule = new ApprovalChainScheduleRequiredLedgerCodeRule("approval chain schedule needs a value");
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
