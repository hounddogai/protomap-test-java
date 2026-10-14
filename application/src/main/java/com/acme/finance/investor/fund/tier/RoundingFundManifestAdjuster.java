package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundManifestAdjuster(double step) implements FundManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
