package com.acme.finance.regreport.attestation.target;

public record CapAttestationForecastAdjuster(double cap) implements AttestationForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationForecast item, double value) {
        return Math.min(value, cap);
    }
}
