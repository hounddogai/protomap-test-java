package com.acme.finance.closeops.elimination.audit;

public record EliminationGroupApprovalLimitOffsetAdjuster(double weight) implements EliminationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(EliminationGroup item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
