package com.acme.finance.spendctl.approvalchain.chainquota;

public record CapApprovalChainRequestAdjuster(double cap) implements ApprovalChainRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainRequest item, double value) {
        return Math.min(value, cap);
    }
}
