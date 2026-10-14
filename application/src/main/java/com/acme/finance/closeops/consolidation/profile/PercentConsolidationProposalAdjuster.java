package com.acme.finance.closeops.consolidation.profile;

public record PercentConsolidationProposalAdjuster(double percent) implements ConsolidationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ConsolidationProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
