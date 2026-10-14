package com.acme.finance.regreport.statutoryreturn.threshold;

/** One step of the statutory return bundle calculation. */
public interface StatutoryReturnBundleFactor {
    String describe();

    double adjust(StatutoryReturnBundle item, double value);
}
