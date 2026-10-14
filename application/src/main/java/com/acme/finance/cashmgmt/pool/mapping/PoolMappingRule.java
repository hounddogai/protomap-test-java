package com.acme.finance.cashmgmt.pool.mapping;

import java.util.List;

/** A rule a pool mapping must pass. Check returns its problems, or none. */
public interface PoolMappingRule {
    List<String> check(PoolMapping item);
}
