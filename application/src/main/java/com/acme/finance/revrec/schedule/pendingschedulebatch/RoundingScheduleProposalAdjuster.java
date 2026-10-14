package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleProposalAdjuster(double step) implements ScheduleProposalStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
