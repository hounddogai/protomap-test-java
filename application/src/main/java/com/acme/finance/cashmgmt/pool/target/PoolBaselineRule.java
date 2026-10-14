package com.acme.finance.cashmgmt.pool.target;

import java.util.List;

/** A rule a pool baseline must pass. Check returns its problems, or none. */
public interface PoolBaselineRule {
    List<String> check(PoolBaseline item);
}
