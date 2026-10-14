package com.acme.finance.closeops.elimination.quota;

import java.util.List;

/** A rule a elimination quota must pass. Check returns its problems, or none. */
public interface EliminationQuotaRule {
    List<String> check(EliminationQuota item);
}
