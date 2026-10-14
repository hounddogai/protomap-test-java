package com.acme.finance.leasing.lease.agreement;

public record LeaseAgreementBookingDateOffsetAdjuster(double weight) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
