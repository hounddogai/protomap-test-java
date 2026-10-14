package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedCollateralSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedCollateralSegmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedCollateralSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
