package com.acme.finance.regreport.attestation.slot;

public record PercentAttestationSlotAdjuster(double percent) implements AttestationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
