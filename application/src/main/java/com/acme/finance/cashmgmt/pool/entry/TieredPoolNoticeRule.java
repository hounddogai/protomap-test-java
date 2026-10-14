package com.acme.finance.cashmgmt.pool.entry;

import java.util.List;

/** A rule a tiered pool notice must pass. Check returns its problems, or none. */
public interface TieredPoolNoticeRule {
    List<String> check(TieredPoolNotice item);
}
