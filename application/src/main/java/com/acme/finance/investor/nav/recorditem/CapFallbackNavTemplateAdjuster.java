package com.acme.finance.investor.nav.recorditem;

public record CapFallbackNavTemplateAdjuster(double cap) implements FallbackNavTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackNavTemplate item, double value) {
        return Math.min(value, cap);
    }
}
