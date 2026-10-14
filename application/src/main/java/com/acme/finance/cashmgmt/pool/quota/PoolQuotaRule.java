package com.acme.finance.cashmgmt.pool.quota;

import java.util.List;

/** A rule a pool quota must pass. Check returns its problems, or none. */
public interface PoolQuotaRule {
    List<String> check(PoolQuota item);
}
