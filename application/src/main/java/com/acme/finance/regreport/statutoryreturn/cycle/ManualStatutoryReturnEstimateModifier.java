package com.acme.finance.regreport.statutoryreturn.cycle;

/** One step of the manual statutory return estimate calculation. */
public interface ManualStatutoryReturnEstimateModifier {
    String describe();

    double adjust(ManualStatutoryReturnEstimate item, double value);
}
