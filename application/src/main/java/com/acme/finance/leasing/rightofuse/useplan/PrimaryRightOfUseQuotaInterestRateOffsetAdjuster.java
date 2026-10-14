package com.acme.finance.leasing.rightofuse.useplan;

public record PrimaryRightOfUseQuotaInterestRateOffsetAdjuster(
        double weight) implements PrimaryRightOfUseQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PrimaryRightOfUseQuota item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
