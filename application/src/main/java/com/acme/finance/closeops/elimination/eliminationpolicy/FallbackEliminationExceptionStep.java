package com.acme.finance.closeops.elimination.eliminationpolicy;

/** One step of the fallback elimination exception calculation. */
public interface FallbackEliminationExceptionStep {
    String describe();

    double adjust(FallbackEliminationException item, double value);
}
