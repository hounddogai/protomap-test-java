package com.acme.finance.credit.covenant.claim;

/** One step of the covenant bundle calculation. */
public interface CovenantBundleModifier {
    String describe();

    double adjust(CovenantBundle item, double value);
}
