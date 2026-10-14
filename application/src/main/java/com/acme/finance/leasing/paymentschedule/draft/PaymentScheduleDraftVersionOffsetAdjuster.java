package com.acme.finance.leasing.paymentschedule.draft;

public record PaymentScheduleDraftVersionOffsetAdjuster(double weight) implements PaymentScheduleDraftFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleDraft item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
