package com.acme.finance.revrec.contract.agreement;

/** One step of the contract group calculation. */
public interface ContractGroupStep {
    String describe();

    double adjust(ContractGroup item, double value);
}
