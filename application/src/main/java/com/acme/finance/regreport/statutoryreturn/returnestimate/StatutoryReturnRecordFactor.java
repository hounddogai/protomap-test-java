package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** One step of the statutory return record calculation. */
public interface StatutoryReturnRecordFactor {
    String describe();

    double adjust(StatutoryReturnRecord item, double value);
}
