package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ApprovalChainScheduleRequiredEntityCodeRule rule = new ApprovalChainScheduleRequiredEntityCodeRule("approval chain schedule needs a value");
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
