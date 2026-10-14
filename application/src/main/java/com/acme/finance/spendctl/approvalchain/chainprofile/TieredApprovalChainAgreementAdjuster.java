package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;

public record TieredApprovalChainAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
