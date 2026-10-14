package com.acme.finance.cashmgmt.forecast.policy;

public record ForecastProposalDiscountOffsetAdjuster(double weight) implements ForecastProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ForecastProposal item, double value) {
        return value + item.getDiscount() * weight;
    }
}
