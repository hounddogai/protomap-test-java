package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

/** A rule a pool request must pass. Check returns its problems, or none. */
public interface PoolRequestRule {
    List<String> check(PoolRequest item);
}
