package com.acme.finance.closeops.consolidation.profile;

public record MinimumConsolidationProposalAdjuster(double minimum) implements ConsolidationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
