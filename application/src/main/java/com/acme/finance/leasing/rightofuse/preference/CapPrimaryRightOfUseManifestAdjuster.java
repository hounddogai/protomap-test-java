package com.acme.finance.leasing.rightofuse.preference;

public record CapPrimaryRightOfUseManifestAdjuster(double cap) implements PrimaryRightOfUseManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryRightOfUseManifest item, double value) {
        return Math.min(value, cap);
    }
}
