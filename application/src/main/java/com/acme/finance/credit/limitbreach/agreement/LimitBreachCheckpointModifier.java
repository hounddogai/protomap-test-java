package com.acme.finance.credit.limitbreach.agreement;

/** One step of the limit breach checkpoint calculation. */
public interface LimitBreachCheckpointModifier {
    String describe();

    double adjust(LimitBreachCheckpoint item, double value);
}
