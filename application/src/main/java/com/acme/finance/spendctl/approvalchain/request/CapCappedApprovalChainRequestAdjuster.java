package com.acme.finance.spendctl.approvalchain.request;

public record CapCappedApprovalChainRequestAdjuster(double cap) implements CappedApprovalChainRequestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedApprovalChainRequest item, double value) {
        return Math.min(value, cap);
    }
}
