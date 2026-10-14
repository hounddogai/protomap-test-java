package com.acme.finance.investor.nav.navcheckpoint;

public record NavMappingPriorityOffsetAdjuster(double weight) implements NavMappingModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(NavMapping item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
