package com.acme.finance.revrec.billing.metric;

/** One step of the regional billing segment calculation. */
public interface RegionalBillingSegmentStep {
    String describe();

    double adjust(RegionalBillingSegment item, double value);
}
