package com.acme.finance.credit.limitbreach.milestone;

/** One step of the primary limit breach checkpoint calculation. */
public interface PrimaryLimitBreachCheckpointFactor {
    String describe();

    double adjust(PrimaryLimitBreachCheckpoint item, double value);
}
