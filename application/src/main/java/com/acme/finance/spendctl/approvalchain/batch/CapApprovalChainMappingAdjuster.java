package com.acme.finance.spendctl.approvalchain.batch;

public record CapApprovalChainMappingAdjuster(double cap) implements ApprovalChainMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainMapping item, double value) {
        return Math.min(value, cap);
    }
}
