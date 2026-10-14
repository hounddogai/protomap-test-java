package com.acme.finance.closeops.elimination.variance;

/** One step of the pending elimination exception calculation. */
public interface PendingEliminationExceptionModifier {
    String describe();

    double adjust(PendingEliminationException item, double value);
}
