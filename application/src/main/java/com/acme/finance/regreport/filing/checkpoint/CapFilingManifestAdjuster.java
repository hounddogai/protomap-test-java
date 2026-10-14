package com.acme.finance.regreport.filing.checkpoint;

public record CapFilingManifestAdjuster(double cap) implements FilingManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingManifest item, double value) {
        return Math.min(value, cap);
    }
}
