package com.acme.finance.credit.creditline.checkpoint;

/** One step of the credit line checkpoint calculation. */
public interface CreditLineCheckpointModifier {
    String describe();

    double adjust(CreditLineCheckpoint item, double value);
}
