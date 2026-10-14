package com.acme.finance.credit.covenant.covenantrecord;

/** One step of the legacy covenant target calculation. */
public interface LegacyCovenantTargetStep {
    String describe();

    double adjust(LegacyCovenantTarget item, double value);
}
