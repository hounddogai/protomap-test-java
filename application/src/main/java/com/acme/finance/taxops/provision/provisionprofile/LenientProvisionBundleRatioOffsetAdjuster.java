package com.acme.finance.taxops.provision.provisionprofile;

public record LenientProvisionBundleRatioOffsetAdjuster(double weight) implements LenientProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(LenientProvisionBundle item, double value) {
        return value + item.getRatio() * weight;
    }
}
