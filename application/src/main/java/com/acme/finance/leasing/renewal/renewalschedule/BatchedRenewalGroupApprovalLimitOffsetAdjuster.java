package com.acme.finance.leasing.renewal.renewalschedule;

public record BatchedRenewalGroupApprovalLimitOffsetAdjuster(double weight) implements BatchedRenewalGroupStep {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(BatchedRenewalGroup item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
