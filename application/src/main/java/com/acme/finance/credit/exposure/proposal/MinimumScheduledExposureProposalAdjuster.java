package com.acme.finance.credit.exposure.proposal;

public record MinimumScheduledExposureProposalAdjuster(double minimum) implements ScheduledExposureProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledExposureProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
