package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;

/** A rule a pool allocation must pass. Check returns its problems, or none. */
public interface PoolAllocationRule {
    List<String> check(PoolAllocation item);
}
