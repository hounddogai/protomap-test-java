package com.acme.finance.leasing.rightofuse.draft;

public record PercentRightOfUseRecordAdjuster(double percent) implements RightOfUseRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
