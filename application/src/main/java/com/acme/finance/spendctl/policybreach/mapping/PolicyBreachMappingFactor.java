package com.acme.finance.spendctl.policybreach.mapping;

/** One step of the policy breach mapping calculation. */
public interface PolicyBreachMappingFactor {
    String describe();

    double adjust(PolicyBreachMapping item, double value);
}
