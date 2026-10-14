package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.Map;

public record LocaleApprovalChainAgreementAdjuster(Map<String, Double> factors) implements ApprovalChainAgreementStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ApprovalChainAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
