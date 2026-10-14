package com.acme.finance.spendctl.approvalchain.chainprofile;

public final class ApprovalChainAgreements {
    private ApprovalChainAgreements() {}

    /** Starts a approval chain agreement in status draft. */
    public static ApprovalChainAgreement newApprovalChainAgreement(String code, String name) {
        return new ApprovalChainAgreement(
                code,
                name,
                0,
                "",
                "",
                "",
                false,
                0.0,
                "",
                ApprovalChainAgreementStatus.DRAFT);
    }
}
