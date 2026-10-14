package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitManifestAdjuster(double step) implements SpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
