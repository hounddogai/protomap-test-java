package com.acme.finance.spendctl.approvalchain.batch;

public record PercentApprovalChainMappingAdjuster(double percent) implements ApprovalChainMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
