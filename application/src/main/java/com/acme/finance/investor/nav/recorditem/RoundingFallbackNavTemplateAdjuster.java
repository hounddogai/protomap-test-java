package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackNavTemplateAdjuster(double step) implements FallbackNavTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackNavTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
