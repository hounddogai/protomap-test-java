package com.acme.finance.regreport.statutoryreturn.returndraft;

/** One step of the tiered statutory return allocation calculation. */
public interface TieredStatutoryReturnAllocationStep {
    String describe();

    double adjust(TieredStatutoryReturnAllocation item, double value);
}
