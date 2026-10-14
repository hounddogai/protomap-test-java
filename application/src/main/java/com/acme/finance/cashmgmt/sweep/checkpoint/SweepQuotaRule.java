package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.List;

/** A rule a sweep quota must pass. Check returns its problems, or none. */
public interface SweepQuotaRule {
    List<String> check(SweepQuota item);
}
