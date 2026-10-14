package com.acme.finance.fpna.variance.forecast;

public record VarianceReservationRevisionOffsetAdjuster(double weight) implements VarianceReservationModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(VarianceReservation item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
