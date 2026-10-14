package com.acme.finance.credit.covenant.mapping;

/** One step of the covenant mapping calculation. */
public interface CovenantMappingAdjuster {
    String describe();

    double adjust(CovenantMapping item, double value);
}
