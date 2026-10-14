package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.List;

/** A rule a performance obligation allocation must pass. Check returns its problems, or none. */
public interface PerformanceObligationAllocationRule {
    List<String> check(PerformanceObligationAllocation item);
}
