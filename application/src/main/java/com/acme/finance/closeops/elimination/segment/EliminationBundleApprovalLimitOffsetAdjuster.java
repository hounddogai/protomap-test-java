package com.acme.finance.closeops.elimination.segment;

public record EliminationBundleApprovalLimitOffsetAdjuster(double weight) implements EliminationBundleModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(EliminationBundle item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
