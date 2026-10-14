package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;

/** A rule a pool override must pass. Check returns its problems, or none. */
public interface PoolOverrideRule {
    List<String> check(PoolOverride item);
}
