package com.acme.finance.credit.exposure.proposal;

import java.util.List;

public record TieredScheduledExposureProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledExposureProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledExposureProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
