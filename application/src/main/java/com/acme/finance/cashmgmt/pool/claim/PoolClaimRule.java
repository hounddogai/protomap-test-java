package com.acme.finance.cashmgmt.pool.claim;

import java.util.List;

/** A rule a pool claim must pass. Check returns its problems, or none. */
public interface PoolClaimRule {
    List<String> check(PoolClaim item);
}
