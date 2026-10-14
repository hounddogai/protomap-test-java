package com.acme.finance.regreport.attestation.schedule;

public record MinimumAttestationScheduleAdjuster(double minimum) implements AttestationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
