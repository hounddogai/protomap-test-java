package com.acme.finance.revrec.contract.baseline;

/** One step of the primary contract cycle calculation. */
public interface PrimaryContractCycleStep {
    String describe();

    double adjust(PrimaryContractCycle item, double value);
}
