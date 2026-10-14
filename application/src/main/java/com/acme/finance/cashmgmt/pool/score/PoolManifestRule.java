package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

/** A rule a pool manifest must pass. Check returns its problems, or none. */
public interface PoolManifestRule {
    List<String> check(PoolManifest item);
}
