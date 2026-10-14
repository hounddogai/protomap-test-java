package com.acme.finance.taxops.taxlot.allocation;

/** One step of the batched tax lot allocation calculation. */
public interface BatchedTaxLotAllocationAdjuster {
    String describe();

    double adjust(BatchedTaxLotAllocation item, double value);
}
