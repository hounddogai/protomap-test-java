package com.acme.finance.spendctl.approvalchain.window;

public record CapApprovalChainWindowAdjuster(double cap) implements ApprovalChainWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainWindow item, double value) {
        return Math.min(value, cap);
    }
}
