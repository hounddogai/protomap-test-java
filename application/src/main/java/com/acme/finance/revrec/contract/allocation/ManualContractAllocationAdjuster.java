package com.acme.finance.revrec.contract.allocation;

/** One step of the manual contract allocation calculation. */
public interface ManualContractAllocationAdjuster {
    String describe();

    double adjust(ManualContractAllocation item, double value);
}
