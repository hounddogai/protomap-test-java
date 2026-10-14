package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedContractAssignmentAdjuster(double step) implements WeightedContractAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedContractAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
