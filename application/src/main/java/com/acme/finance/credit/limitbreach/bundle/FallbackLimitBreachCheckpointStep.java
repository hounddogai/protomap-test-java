package com.acme.finance.credit.limitbreach.bundle;

/** One step of the fallback limit breach checkpoint calculation. */
public interface FallbackLimitBreachCheckpointStep {
    String describe();

    double adjust(FallbackLimitBreachCheckpoint item, double value);
}
