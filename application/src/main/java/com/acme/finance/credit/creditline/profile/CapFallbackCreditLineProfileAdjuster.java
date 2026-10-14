package com.acme.finance.credit.creditline.profile;

public record CapFallbackCreditLineProfileAdjuster(double cap) implements FallbackCreditLineProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCreditLineProfile item, double value) {
        return Math.min(value, cap);
    }
}
