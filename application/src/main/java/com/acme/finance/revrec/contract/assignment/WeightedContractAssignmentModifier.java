package com.acme.finance.revrec.contract.assignment;

/** One step of the weighted contract assignment calculation. */
public interface WeightedContractAssignmentModifier {
    String describe();

    double adjust(WeightedContractAssignment item, double value);
}
