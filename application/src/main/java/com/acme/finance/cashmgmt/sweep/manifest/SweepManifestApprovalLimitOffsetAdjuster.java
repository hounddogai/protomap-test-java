package com.acme.finance.cashmgmt.sweep.manifest;

public record SweepManifestApprovalLimitOffsetAdjuster(double weight) implements SweepManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(SweepManifest item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
