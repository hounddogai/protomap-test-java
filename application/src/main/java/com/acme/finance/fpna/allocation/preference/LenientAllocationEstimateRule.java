package com.acme.finance.fpna.allocation.preference;

import java.util.List;

/** A rule a lenient allocation estimate must pass. Check returns its problems, or none. */
public interface LenientAllocationEstimateRule {
    List<String> check(LenientAllocationEstimate item);
}
