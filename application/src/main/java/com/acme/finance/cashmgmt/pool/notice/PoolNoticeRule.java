package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

/** A rule a pool notice must pass. Check returns its problems, or none. */
public interface PoolNoticeRule {
    List<String> check(PoolNotice item);
}
