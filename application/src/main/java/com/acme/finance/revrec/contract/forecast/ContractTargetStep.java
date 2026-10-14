package com.acme.finance.revrec.contract.forecast;

/** One step of the contract target calculation. */
public interface ContractTargetStep {
    String describe();

    double adjust(ContractTarget item, double value);
}
