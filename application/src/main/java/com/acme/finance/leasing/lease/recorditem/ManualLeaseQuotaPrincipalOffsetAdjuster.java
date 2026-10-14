package com.acme.finance.leasing.lease.recorditem;

public record ManualLeaseQuotaPrincipalOffsetAdjuster(double weight) implements ManualLeaseQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(ManualLeaseQuota item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
