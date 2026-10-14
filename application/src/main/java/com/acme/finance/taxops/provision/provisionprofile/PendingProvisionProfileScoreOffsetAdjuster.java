package com.acme.finance.taxops.provision.provisionprofile;

public record PendingProvisionProfileScoreOffsetAdjuster(double weight) implements PendingProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(PendingProvisionProfile item, double value) {
        return value + item.getScore() * weight;
    }
}
