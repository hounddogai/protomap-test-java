package com.acme.finance.investor.distribution.profile;

/** One step of the global distribution profile calculation. */
public interface GlobalDistributionProfileStep {
    String describe();

    double adjust(GlobalDistributionProfile item, double value);
}
