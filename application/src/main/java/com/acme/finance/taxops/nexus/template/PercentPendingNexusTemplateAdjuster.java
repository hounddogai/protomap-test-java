package com.acme.finance.taxops.nexus.template;

public record PercentPendingNexusTemplateAdjuster(double percent) implements PendingNexusTemplateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingNexusTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
