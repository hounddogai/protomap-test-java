package com.acme.finance.investor.fund.tier;

/** One step of the batched fund plan calculation. */
public interface BatchedFundPlanFactor {
    String describe();

    double adjust(BatchedFundPlan item, double value);
}
