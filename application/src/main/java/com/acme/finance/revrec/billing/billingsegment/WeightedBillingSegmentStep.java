package com.acme.finance.revrec.billing.billingsegment;

/** One step of the weighted billing segment calculation. */
public interface WeightedBillingSegmentStep {
    String describe();

    double adjust(WeightedBillingSegment item, double value);
}
