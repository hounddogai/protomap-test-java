package com.acme.finance.cashmgmt.forecast.policy;

public record MinimumForecastProposalAdjuster(double minimum) implements ForecastProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
