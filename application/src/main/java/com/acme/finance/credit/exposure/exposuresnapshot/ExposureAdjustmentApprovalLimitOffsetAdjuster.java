package com.acme.finance.credit.exposure.exposuresnapshot;

public record ExposureAdjustmentApprovalLimitOffsetAdjuster(double weight) implements ExposureAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ExposureAdjustment item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
