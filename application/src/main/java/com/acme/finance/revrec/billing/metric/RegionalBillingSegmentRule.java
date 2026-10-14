package com.acme.finance.revrec.billing.metric;

import java.util.List;

/** A rule a regional billing segment must pass. Check returns its problems, or none. */
public interface RegionalBillingSegmentRule {
    List<String> check(RegionalBillingSegment item);
}
