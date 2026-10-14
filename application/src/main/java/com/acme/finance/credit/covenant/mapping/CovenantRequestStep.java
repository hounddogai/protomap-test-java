package com.acme.finance.credit.covenant.mapping;

/** One step of the covenant request calculation. */
public interface CovenantRequestStep {
    String describe();

    double adjust(CovenantRequest item, double value);
}
