package com.acme.finance.revrec.contract.forecast;

/** One step of the contract milestone calculation. */
public interface ContractMilestoneStep {
    String describe();

    double adjust(ContractMilestone item, double value);
}
