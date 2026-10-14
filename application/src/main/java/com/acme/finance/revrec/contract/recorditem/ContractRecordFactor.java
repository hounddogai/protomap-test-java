package com.acme.finance.revrec.contract.recorditem;

/** One step of the contract record calculation. */
public interface ContractRecordFactor {
    String describe();

    double adjust(ContractRecord item, double value);
}
