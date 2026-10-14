package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastProposalAdjuster(double step) implements ForecastProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
