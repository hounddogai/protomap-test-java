package com.acme.finance.fpna.variance.metric;

import java.util.List;

/** A rule a variance allocation must pass. Check returns its problems, or none. */
public interface VarianceAllocationRule {
    List<String> check(VarianceAllocation item);
}
