package com.acme.finance.regreport.attestation.schedule;

import java.util.Map;

public record LabelAttestationScheduleAdjuster(Map<String, Double> factors) implements AttestationScheduleAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AttestationSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
