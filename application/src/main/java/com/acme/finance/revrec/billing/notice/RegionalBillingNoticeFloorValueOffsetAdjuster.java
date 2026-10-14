package com.acme.finance.revrec.billing.notice;

public record RegionalBillingNoticeFloorValueOffsetAdjuster(double weight) implements RegionalBillingNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RegionalBillingNotice item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
