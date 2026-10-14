package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.List;

/** A rule a legacy cash position quota must pass. Check returns its problems, or none. */
public interface LegacyCashPositionQuotaRule {
    List<String> check(LegacyCashPositionQuota item);
}
