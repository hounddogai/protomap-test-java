package com.acme.finance.spendctl.approvalchain.variance;

public final class ApprovalChainExceptions {
    private ApprovalChainExceptions() {}

    /** Starts a approval chain exception in status requested. */
    public static ApprovalChainException newApprovalChainException(String code, String title) {
        return new ApprovalChainException(code, title, 0.0, 0.0, "", "", ApprovalChainExceptionStatus.REQUESTED);
    }
}
