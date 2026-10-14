package com.acme.finance.investor.allocation.rule;

/** One step of the regional allocation rule calculation. */
public interface RegionalAllocationRuleFactor {
    String describe();

    double adjust(RegionalAllocationRule item, double value);
}
