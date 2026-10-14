package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** One step of the batched schedule claim calculation. */
public interface BatchedScheduleClaimFactor {
    String describe();

    double adjust(BatchedScheduleClaim item, double value);
}
