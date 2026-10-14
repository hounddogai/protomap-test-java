package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;

/** A rule a scheduled consolidation quota must pass. Check returns its problems, or none. */
public interface ScheduledConsolidationQuotaRule {
    List<String> check(ScheduledConsolidationQuota item);
}
