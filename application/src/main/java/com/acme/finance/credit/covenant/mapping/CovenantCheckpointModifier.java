package com.acme.finance.credit.covenant.mapping;

/** One step of the covenant checkpoint calculation. */
public interface CovenantCheckpointModifier {
    String describe();

    double adjust(CovenantCheckpoint item, double value);
}
