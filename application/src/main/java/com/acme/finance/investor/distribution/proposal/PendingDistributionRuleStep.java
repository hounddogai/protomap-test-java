package com.acme.finance.investor.distribution.proposal;

/** One step of the pending distribution rule calculation. */
public interface PendingDistributionRuleStep {
    String describe();

    double adjust(PendingDistributionRule item, double value);
}
