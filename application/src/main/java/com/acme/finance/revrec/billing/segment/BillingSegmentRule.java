package com.acme.finance.revrec.billing.segment;

import java.util.List;

/** A rule a billing segment must pass. Check returns its problems, or none. */
public interface BillingSegmentRule {
    List<String> check(BillingSegment item);
}
