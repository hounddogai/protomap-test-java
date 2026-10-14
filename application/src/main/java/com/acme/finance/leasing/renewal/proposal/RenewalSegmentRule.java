package com.acme.finance.leasing.renewal.proposal;

import java.util.List;

/** A rule a renewal segment must pass. Check returns its problems, or none. */
public interface RenewalSegmentRule {
    List<String> check(RenewalSegment item);
}
