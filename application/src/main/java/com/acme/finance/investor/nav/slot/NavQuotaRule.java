package com.acme.finance.investor.nav.slot;

import java.util.List;

/** A rule a nav quota must pass. Check returns its problems, or none. */
public interface NavQuotaRule {
    List<String> check(NavQuota item);
}
