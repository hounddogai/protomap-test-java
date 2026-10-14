package com.acme.finance.spendctl.approvalchain.checkpoint;

public final class ApprovalChainTemplates {
    private ApprovalChainTemplates() {}

    /** Starts a approval chain template in status requested. */
    public static ApprovalChainTemplate newApprovalChainTemplate(String code, String name) {
        return new ApprovalChainTemplate(code, name, "", "", 0.0, 0, 0.0, ApprovalChainTemplateStatus.REQUESTED);
    }
}
