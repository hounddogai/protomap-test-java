package com.acme.finance.investor.allocation.rule;

/** One step of the default allocation policy calculation. */
public interface DefaultAllocationPolicyFactor {
    String describe();

    double adjust(DefaultAllocationPolicy item, double value);
}
