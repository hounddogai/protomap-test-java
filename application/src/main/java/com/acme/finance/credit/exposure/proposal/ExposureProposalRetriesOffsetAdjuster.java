package com.acme.finance.credit.exposure.proposal;

public record ExposureProposalRetriesOffsetAdjuster(double weight) implements ExposureProposalFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ExposureProposal item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
