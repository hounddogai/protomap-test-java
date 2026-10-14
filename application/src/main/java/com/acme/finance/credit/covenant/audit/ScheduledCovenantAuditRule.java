package com.acme.finance.credit.covenant.audit;

import java.util.List;

/** A rule a scheduled covenant audit must pass. Check returns its problems, or none. */
public interface ScheduledCovenantAuditRule {
    List<String> check(ScheduledCovenantAudit item);
}
