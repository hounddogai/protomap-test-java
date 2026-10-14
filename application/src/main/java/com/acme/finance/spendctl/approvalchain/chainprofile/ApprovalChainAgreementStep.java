package com.acme.finance.spendctl.approvalchain.chainprofile;

/** One step of the approval chain agreement calculation. */
public interface ApprovalChainAgreementStep {
    String describe();

    double adjust(ApprovalChainAgreement item, double value);
}
