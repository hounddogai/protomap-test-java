package com.acme.finance.closeops.elimination.window;

/** One step of the elimination slot calculation. */
public interface EliminationSlotFactor {
    String describe();

    double adjust(EliminationSlot item, double value);
}
