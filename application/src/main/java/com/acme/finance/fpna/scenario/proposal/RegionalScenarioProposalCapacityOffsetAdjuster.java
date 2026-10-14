package com.acme.finance.fpna.scenario.proposal;

public record RegionalScenarioProposalCapacityOffsetAdjuster(
        double weight) implements RegionalScenarioProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(RegionalScenarioProposal item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
