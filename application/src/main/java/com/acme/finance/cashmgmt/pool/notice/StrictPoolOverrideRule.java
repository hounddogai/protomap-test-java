package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

/** A rule a strict pool override must pass. Check returns its problems, or none. */
public interface StrictPoolOverrideRule {
    List<String> check(StrictPoolOverride item);
}
