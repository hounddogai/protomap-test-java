package com.acme.finance.taxops.taxlot.cycle;

/** One step of the pending tax lot cycle calculation. */
public interface PendingTaxLotCycleAdjuster {
    String describe();

    double adjust(PendingTaxLotCycle item, double value);
}
