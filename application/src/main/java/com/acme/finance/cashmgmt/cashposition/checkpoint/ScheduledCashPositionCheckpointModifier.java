package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** One step of the scheduled cash position checkpoint calculation. */
public interface ScheduledCashPositionCheckpointModifier {
    String describe();

    double adjust(ScheduledCashPositionCheckpoint item, double value);
}
