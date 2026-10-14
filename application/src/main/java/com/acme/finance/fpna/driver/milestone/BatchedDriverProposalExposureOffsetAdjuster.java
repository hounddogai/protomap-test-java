package com.acme.finance.fpna.driver.milestone;

public record BatchedDriverProposalExposureOffsetAdjuster(double weight) implements BatchedDriverProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(BatchedDriverProposal item, double value) {
        return value + item.getExposure() * weight;
    }
}
