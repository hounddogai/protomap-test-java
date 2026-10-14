package com.acme.finance.leasing.renewal.reservation;

public record LenientRenewalNoticeFloorValueOffsetAdjuster(double weight) implements LenientRenewalNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(LenientRenewalNotice item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
