package com.acme.finance.revrec.schedule.globalschedulebatch;

/** One step of the primary schedule batch calculation. */
public interface PrimaryScheduleBatchModifier {
    String describe();

    double adjust(PrimaryScheduleBatch item, double value);
}
