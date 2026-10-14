package com.acme.finance.leasing.renewal.renewalschedule;

public record RenewalQuotaApprovalLimitOffsetAdjuster(double weight) implements RenewalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(RenewalQuota item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
