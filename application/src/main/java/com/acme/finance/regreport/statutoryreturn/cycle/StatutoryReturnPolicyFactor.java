package com.acme.finance.regreport.statutoryreturn.cycle;

/** One step of the statutory return policy calculation. */
public interface StatutoryReturnPolicyFactor {
    String describe();

    double adjust(StatutoryReturnPolicy item, double value);
}
