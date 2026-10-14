package com.acme.finance.spendctl.approvalchain.request;

public final class ApprovalChainSchedules {
    private ApprovalChainSchedules() {}

    /** Starts a approval chain schedule in status open. */
    public static ApprovalChainSchedule newApprovalChainSchedule(String code, String title) {
        return new ApprovalChainSchedule(code, title, "", 0.0, "", ApprovalChainScheduleStatus.OPEN);
    }
}
