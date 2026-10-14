package com.acme.finance.spendctl.policybreach.rollup;

/** One step of the weighted policy breach mapping calculation. */
public interface WeightedPolicyBreachMappingFactor {
    String describe();

    double adjust(WeightedPolicyBreachMapping item, double value);
}
