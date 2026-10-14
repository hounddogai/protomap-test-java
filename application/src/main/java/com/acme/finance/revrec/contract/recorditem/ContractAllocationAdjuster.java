package com.acme.finance.revrec.contract.recorditem;

/** One step of the contract allocation calculation. */
public interface ContractAllocationAdjuster {
    String describe();

    double adjust(ContractAllocation item, double value);
}
