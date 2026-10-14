package com.acme.finance.regreport.attestation.schedule;

public record PercentAttestationScheduleAdjuster(double percent) implements AttestationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
