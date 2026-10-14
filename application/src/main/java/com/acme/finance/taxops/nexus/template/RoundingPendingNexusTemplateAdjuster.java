package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingNexusTemplateAdjuster(double step) implements PendingNexusTemplateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingNexusTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
