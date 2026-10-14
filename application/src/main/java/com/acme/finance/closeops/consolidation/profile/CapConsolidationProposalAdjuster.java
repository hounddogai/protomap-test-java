package com.acme.finance.closeops.consolidation.profile;

public record CapConsolidationProposalAdjuster(double cap) implements ConsolidationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationProposal item, double value) {
        return Math.min(value, cap);
    }
}
