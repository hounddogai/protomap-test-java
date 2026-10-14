package com.acme.finance.taxops.nexus.template;

public record CapPendingNexusTemplateAdjuster(double cap) implements PendingNexusTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingNexusTemplate item, double value) {
        return Math.min(value, cap);
    }
}
