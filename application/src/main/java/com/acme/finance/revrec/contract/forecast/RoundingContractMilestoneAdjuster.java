package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractMilestoneAdjuster(double step) implements ContractMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
