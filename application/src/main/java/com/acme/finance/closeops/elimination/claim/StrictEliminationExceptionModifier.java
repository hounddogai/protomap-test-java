package com.acme.finance.closeops.elimination.claim;

/** One step of the strict elimination exception calculation. */
public interface StrictEliminationExceptionModifier {
    String describe();

    double adjust(StrictEliminationException item, double value);
}
