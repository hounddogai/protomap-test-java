package com.acme.finance.investor.capitalcall.manifest;

public record CapitalCallManifestMarginOffsetAdjuster(double weight) implements CapitalCallManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(CapitalCallManifest item, double value) {
        return value + item.getMargin() * weight;
    }
}
