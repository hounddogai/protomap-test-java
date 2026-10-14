package com.acme.finance.leasing.rightofuse.proposal;

public record PercentRightOfUseMappingAdjuster(double percent) implements RightOfUseMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
