package com.acme.finance.cashmgmt.pool.slot;

import java.util.List;

/** A rule a pool digest must pass. Check returns its problems, or none. */
public interface PoolDigestRule {
    List<String> check(PoolDigest item);
}
