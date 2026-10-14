package com.acme.finance.revrec.contract.rollup;

/** One step of the contract rollup calculation. */
public interface ContractRollupAdjuster {
    String describe();

    double adjust(ContractRollup item, double value);
}
