package com.acme.finance.spendctl.approvalchain.chainprofile;

public record CapGlobalApprovalChainProfileAdjuster(double cap) implements GlobalApprovalChainProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalApprovalChainProfile item, double value) {
        return Math.min(value, cap);
    }
}
