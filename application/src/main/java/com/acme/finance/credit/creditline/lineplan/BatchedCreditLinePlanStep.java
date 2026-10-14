package com.acme.finance.credit.creditline.lineplan;

/** One step of the batched credit line plan calculation. */
public interface BatchedCreditLinePlanStep {
    String describe();

    double adjust(BatchedCreditLinePlan item, double value);
}
