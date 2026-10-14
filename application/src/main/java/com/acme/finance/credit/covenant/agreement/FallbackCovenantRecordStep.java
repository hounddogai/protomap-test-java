package com.acme.finance.credit.covenant.agreement;

/** One step of the fallback covenant record calculation. */
public interface FallbackCovenantRecordStep {
    String describe();

    double adjust(FallbackCovenantRecord item, double value);
}
