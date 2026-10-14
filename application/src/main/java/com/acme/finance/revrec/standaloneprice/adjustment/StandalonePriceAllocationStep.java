package com.acme.finance.revrec.standaloneprice.adjustment;

/** One step of the standalone price allocation calculation. */
public interface StandalonePriceAllocationStep {
    String describe();

    double adjust(StandalonePriceAllocation item, double value);
}
