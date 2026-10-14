package com.acme.finance.cashmgmt.forecast.policy;

public record CapForecastProposalAdjuster(double cap) implements ForecastProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastProposal item, double value) {
        return Math.min(value, cap);
    }
}
