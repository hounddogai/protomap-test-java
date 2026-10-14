package com.acme.finance.cashmgmt.pool.claim;

import java.util.List;

/** A rule a rolling pool digest must pass. Check returns its problems, or none. */
public interface RollingPoolDigestRule {
    List<String> check(RollingPoolDigest item);
}
