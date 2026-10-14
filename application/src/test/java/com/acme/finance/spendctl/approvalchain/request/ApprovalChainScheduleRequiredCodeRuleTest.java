package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainScheduleRequiredCodeRule rule = new ApprovalChainScheduleRequiredCodeRule("approval chain schedule needs a value");
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
