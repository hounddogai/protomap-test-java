package com.acme.finance.credit.creditline.segment;

public record CapScheduledCreditLineManifestAdjuster(double cap) implements ScheduledCreditLineManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCreditLineManifest item, double value) {
        return Math.min(value, cap);
    }
}
