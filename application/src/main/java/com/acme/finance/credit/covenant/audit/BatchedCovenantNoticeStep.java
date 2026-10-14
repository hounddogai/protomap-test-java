package com.acme.finance.credit.covenant.audit;

/** One step of the batched covenant notice calculation. */
public interface BatchedCovenantNoticeStep {
    String describe();

    double adjust(BatchedCovenantNotice item, double value);
}
