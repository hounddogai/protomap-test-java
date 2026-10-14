package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainAgreementAdjuster(double step) implements ApprovalChainAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
