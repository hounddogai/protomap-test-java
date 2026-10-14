package com.acme.finance.credit.covenant.allocation;

/** One step of the covenant policy calculation. */
public interface CovenantPolicyFactor {
    String describe();

    double adjust(CovenantPolicy item, double value);
}
