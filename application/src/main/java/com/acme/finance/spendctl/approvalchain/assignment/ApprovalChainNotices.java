package com.acme.finance.spendctl.approvalchain.assignment;

public final class ApprovalChainNotices {
    private ApprovalChainNotices() {}

    /** Starts a approval chain notice in status draft. */
    public static ApprovalChainNotice newApprovalChainNotice(String code, String name) {
        return new ApprovalChainNotice(code, name, 0.0, "", "", 0, "", 0, 0.0, 0.0, ApprovalChainNoticeStatus.DRAFT);
    }
}
