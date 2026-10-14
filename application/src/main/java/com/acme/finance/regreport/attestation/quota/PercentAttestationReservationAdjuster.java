package com.acme.finance.regreport.attestation.quota;

public record PercentAttestationReservationAdjuster(double percent) implements AttestationReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
