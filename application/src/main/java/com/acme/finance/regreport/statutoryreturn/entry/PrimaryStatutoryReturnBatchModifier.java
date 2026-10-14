package com.acme.finance.regreport.statutoryreturn.entry;

/** One step of the primary statutory return batch calculation. */
public interface PrimaryStatutoryReturnBatchModifier {
    String describe();

    double adjust(PrimaryStatutoryReturnBatch item, double value);
}
