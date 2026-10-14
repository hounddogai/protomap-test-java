package com.acme.finance.investor.allocation.variance;

import java.util.List;

/** A rule a allocation variance must pass. Check returns its problems, or none. */
public interface AllocationVarianceRule {
    List<String> check(AllocationVariance item);
}
