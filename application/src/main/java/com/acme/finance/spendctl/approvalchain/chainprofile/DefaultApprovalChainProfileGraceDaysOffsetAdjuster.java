package com.acme.finance.spendctl.approvalchain.chainprofile;

public record DefaultApprovalChainProfileGraceDaysOffsetAdjuster(
        double weight) implements DefaultApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(DefaultApprovalChainProfile item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
