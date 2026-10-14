package com.acme.finance.revrec.contract.cycle;

/** One step of the contract cycle calculation. */
public interface ContractCycleModifier {
    String describe();

    double adjust(ContractCycle item, double value);
}
