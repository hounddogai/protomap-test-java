package com.acme.finance.cashmgmt.bankstatement.manifest;

public record BankStatementManifestThresholdOffsetAdjuster(double weight) implements BankStatementManifestFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(BankStatementManifest item, double value) {
        return value + item.getThreshold() * weight;
    }
}
