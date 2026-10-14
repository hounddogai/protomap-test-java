package com.acme.finance.revrec.contract.variance;

/** One step of the contract checkpoint calculation. */
public interface ContractCheckpointModifier {
    String describe();

    double adjust(ContractCheckpoint item, double value);
}
