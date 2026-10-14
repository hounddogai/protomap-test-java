package com.acme.finance.regreport.attestation.schedule;

public record AttestationScheduleThresholdOffsetAdjuster(double weight) implements AttestationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(AttestationSchedule item, double value) {
        return value + item.getThreshold() * weight;
    }
}
