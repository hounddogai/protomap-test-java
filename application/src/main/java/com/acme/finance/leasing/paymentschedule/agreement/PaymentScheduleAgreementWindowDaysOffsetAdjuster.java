package com.acme.finance.leasing.paymentschedule.agreement;

public record PaymentScheduleAgreementWindowDaysOffsetAdjuster(
        double weight) implements PaymentScheduleAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleAgreement item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
