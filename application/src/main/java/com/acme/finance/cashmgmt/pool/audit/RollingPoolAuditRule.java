package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;

/** A rule a rolling pool audit must pass. Check returns its problems, or none. */
public interface RollingPoolAuditRule {
    List<String> check(RollingPoolAudit item);
}
