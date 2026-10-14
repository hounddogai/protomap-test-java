package com.acme.finance.investor.nav.draft;

import java.util.List;

/** A rule a scheduled nav quota must pass. Check returns its problems, or none. */
public interface ScheduledNavQuotaRule {
    List<String> check(ScheduledNavQuota item);
}
