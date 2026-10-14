package com.acme.finance.revrec.deferral.window;

public record PendingDeferralCheckpointApprovalLimitOffsetAdjuster(
        double weight) implements PendingDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(PendingDeferralCheckpoint item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
