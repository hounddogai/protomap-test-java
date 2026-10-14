package com.acme.finance.closeops.periodclose.summary;

import java.util.List;

/** A rule a capped period close audit must pass. Check returns its problems, or none. */
public interface CappedPeriodCloseAuditRule {
    List<String> check(CappedPeriodCloseAudit item);
}
