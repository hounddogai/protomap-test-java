package com.acme.finance.closeops.periodclose.window;

import java.util.List;

/** A rule a period close audit must pass. Check returns its problems, or none. */
public interface PeriodCloseAuditRule {
    List<String> check(PeriodCloseAudit item);
}
