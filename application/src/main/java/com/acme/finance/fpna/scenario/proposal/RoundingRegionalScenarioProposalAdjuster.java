package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalScenarioProposalAdjuster(double step) implements RegionalScenarioProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalScenarioProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
