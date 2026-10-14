package com.acme.finance.regreport.statutoryreturn.estimate;

/** One step of the default statutory return slot calculation. */
public interface DefaultStatutoryReturnSlotFactor {
    String describe();

    double adjust(DefaultStatutoryReturnSlot item, double value);
}
