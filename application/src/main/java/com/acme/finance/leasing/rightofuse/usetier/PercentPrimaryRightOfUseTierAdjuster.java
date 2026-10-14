package com.acme.finance.leasing.rightofuse.usetier;

public record PercentPrimaryRightOfUseTierAdjuster(double percent) implements PrimaryRightOfUseTierStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryRightOfUseTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
