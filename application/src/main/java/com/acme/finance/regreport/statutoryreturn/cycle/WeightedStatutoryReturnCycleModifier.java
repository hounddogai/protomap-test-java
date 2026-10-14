package com.acme.finance.regreport.statutoryreturn.cycle;

/** One step of the weighted statutory return cycle calculation. */
public interface WeightedStatutoryReturnCycleModifier {
    String describe();

    double adjust(WeightedStatutoryReturnCycle item, double value);
}
