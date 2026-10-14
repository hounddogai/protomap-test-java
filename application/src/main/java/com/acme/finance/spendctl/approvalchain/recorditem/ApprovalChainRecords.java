package com.acme.finance.spendctl.approvalchain.recorditem;

public final class ApprovalChainRecords {
    private ApprovalChainRecords() {}

    /** Starts a approval chain record in status new. */
    public static ApprovalChainRecord newApprovalChainRecord(String code, String name) {
        return new ApprovalChainRecord(code, name, "", 0.0, 0, 0, 0.0, 0.0, "", 0, 0.0, ApprovalChainRecordStatus.NEW);
    }
}
