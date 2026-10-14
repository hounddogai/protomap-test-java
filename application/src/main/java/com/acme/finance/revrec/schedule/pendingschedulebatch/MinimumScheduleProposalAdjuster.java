package com.acme.finance.revrec.schedule.pendingschedulebatch;

public record MinimumScheduleProposalAdjuster(double minimum) implements ScheduleProposalStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
