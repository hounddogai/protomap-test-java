package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;

/** A rule a pool preference must pass. Check returns its problems, or none. */
public interface PoolPreferenceRule {
    List<String> check(PoolPreference item);
}
