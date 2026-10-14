package com.acme.finance.leasing.rightofuse.request;

public record PercentPendingRightOfUseRequestAdjuster(double percent) implements PendingRightOfUseRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingRightOfUseRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
