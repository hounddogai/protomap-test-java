package com.acme.finance.spendctl.approvalchain.request;

public record PercentCappedApprovalChainRequestAdjuster(double percent) implements CappedApprovalChainRequestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedApprovalChainRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
