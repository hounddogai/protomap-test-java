package com.acme.finance.fpna.allocation.rollup;

import java.util.List;

/** A rule a tiered allocation rollup must pass. Check returns its problems, or none. */
public interface TieredAllocationRollupRule {
    List<String> check(TieredAllocationRollup item);
}
