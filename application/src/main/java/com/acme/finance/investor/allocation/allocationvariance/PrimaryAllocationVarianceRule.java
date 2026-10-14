package com.acme.finance.investor.allocation.allocationvariance;

import java.util.List;

/** A rule a primary allocation variance must pass. Check returns its problems, or none. */
public interface PrimaryAllocationVarianceRule {
    List<String> check(PrimaryAllocationVariance item);
}
