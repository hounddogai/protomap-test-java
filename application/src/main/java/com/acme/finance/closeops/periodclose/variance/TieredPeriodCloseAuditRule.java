package com.acme.finance.closeops.periodclose.variance;

import java.util.List;

/** A rule a tiered period close audit must pass. Check returns its problems, or none. */
public interface TieredPeriodCloseAuditRule {
    List<String> check(TieredPeriodCloseAudit item);
}
