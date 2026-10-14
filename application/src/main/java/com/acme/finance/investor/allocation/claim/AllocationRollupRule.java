package com.acme.finance.investor.allocation.claim;

import java.util.List;

/** A rule a allocation rollup must pass. Check returns its problems, or none. */
public interface AllocationRollupRule {
    List<String> check(AllocationRollup item);
}
