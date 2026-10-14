package com.acme.finance.regreport.attestation.target;

public record AttestationForecastTenorDaysOffsetAdjuster(double weight) implements AttestationForecastModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(AttestationForecast item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
