package com.acme.finance.investor.capitalcall.budget;

import java.util.List;

/** A rule a capital call quota must pass. Check returns its problems, or none. */
public interface CapitalCallQuotaRule {
    List<String> check(CapitalCallQuota item);
}
