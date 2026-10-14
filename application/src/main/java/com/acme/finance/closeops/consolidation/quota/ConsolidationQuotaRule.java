package com.acme.finance.closeops.consolidation.quota;

import java.util.List;

/** A rule a consolidation quota must pass. Check returns its problems, or none. */
public interface ConsolidationQuotaRule {
    List<String> check(ConsolidationQuota item);
}
