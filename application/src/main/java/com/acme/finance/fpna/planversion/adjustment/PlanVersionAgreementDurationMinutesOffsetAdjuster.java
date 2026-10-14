package com.acme.finance.fpna.planversion.adjustment;

public record PlanVersionAgreementDurationMinutesOffsetAdjuster(double weight) implements PlanVersionAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PlanVersionAgreement item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
