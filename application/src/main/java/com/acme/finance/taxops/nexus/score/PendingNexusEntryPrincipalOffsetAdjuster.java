package com.acme.finance.taxops.nexus.score;

public record PendingNexusEntryPrincipalOffsetAdjuster(double weight) implements PendingNexusEntryFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(PendingNexusEntry item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
