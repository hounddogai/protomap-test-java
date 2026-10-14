package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;

public record TieredScheduleProposalAdjuster(List<Double> bounds, List<Double> rates) implements ScheduleProposalStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
