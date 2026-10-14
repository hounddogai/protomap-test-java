package com.acme.finance.revrec.contract.assignment;

public record WeightedContractAssignmentInterestRateOffsetAdjuster(
        double weight) implements WeightedContractAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(WeightedContractAssignment item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
