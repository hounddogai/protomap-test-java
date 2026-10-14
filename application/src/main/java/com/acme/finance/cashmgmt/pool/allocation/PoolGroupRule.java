package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;

/** A rule a pool group must pass. Check returns its problems, or none. */
public interface PoolGroupRule {
    List<String> check(PoolGroup item);
}
