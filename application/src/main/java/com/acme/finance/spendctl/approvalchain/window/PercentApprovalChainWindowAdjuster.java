package com.acme.finance.spendctl.approvalchain.window;

public record PercentApprovalChainWindowAdjuster(double percent) implements ApprovalChainWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
