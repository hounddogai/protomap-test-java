package com.acme.finance.revrec.contract.assignment;

public record PercentWeightedContractAssignmentAdjuster(double percent) implements WeightedContractAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedContractAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
