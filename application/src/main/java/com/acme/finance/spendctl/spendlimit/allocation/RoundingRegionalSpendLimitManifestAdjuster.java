package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalSpendLimitManifestAdjuster(double step) implements RegionalSpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalSpendLimitManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
