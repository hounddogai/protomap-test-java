package com.acme.finance.spendctl.approvalchain.chainprofile;

public record CapApprovalChainAgreementAdjuster(double cap) implements ApprovalChainAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainAgreement item, double value) {
        return Math.min(value, cap);
    }
}
