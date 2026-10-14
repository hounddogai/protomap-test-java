package com.acme.finance.closeops.consolidation.profile;

public record ConsolidationProposalUpdatedAtOffsetAdjuster(double weight) implements ConsolidationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ConsolidationProposal item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
