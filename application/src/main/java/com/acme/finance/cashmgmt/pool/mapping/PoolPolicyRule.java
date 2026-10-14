package com.acme.finance.cashmgmt.pool.mapping;

import java.util.List;

/** A rule a pool policy must pass. Check returns its problems, or none. */
public interface PoolPolicyRule {
    List<String> check(PoolPolicy item);
}
