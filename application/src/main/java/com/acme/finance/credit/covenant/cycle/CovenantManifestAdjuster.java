package com.acme.finance.credit.covenant.cycle;

/** One step of the covenant manifest calculation. */
public interface CovenantManifestAdjuster {
    String describe();

    double adjust(CovenantManifest item, double value);
}
