package com.acme.finance.revrec.schedule.pendingschedulebatch;

public record CapScheduleProposalAdjuster(double cap) implements ScheduleProposalStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleProposal item, double value) {
        return Math.min(value, cap);
    }
}
