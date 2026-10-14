package com.acme.finance.fpna.driver.proposal;

public record WeightedDriverProposalFloorValueOffsetAdjuster(double weight) implements WeightedDriverProposalFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(WeightedDriverProposal item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
