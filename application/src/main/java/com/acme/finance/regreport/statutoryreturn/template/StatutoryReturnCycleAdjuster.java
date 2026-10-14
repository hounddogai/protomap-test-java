package com.acme.finance.regreport.statutoryreturn.template;

/** One step of the statutory return cycle calculation. */
public interface StatutoryReturnCycleAdjuster {
    String describe();

    double adjust(StatutoryReturnCycle item, double value);
}
