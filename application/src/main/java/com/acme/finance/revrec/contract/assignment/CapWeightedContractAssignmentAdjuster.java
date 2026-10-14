package com.acme.finance.revrec.contract.assignment;

public record CapWeightedContractAssignmentAdjuster(double cap) implements WeightedContractAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedContractAssignment item, double value) {
        return Math.min(value, cap);
    }
}
