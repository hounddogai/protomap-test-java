package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

/** A rule a weighted billing segment must pass. Check returns its problems, or none. */
public interface WeightedBillingSegmentRule {
    List<String> check(WeightedBillingSegment item);
}
