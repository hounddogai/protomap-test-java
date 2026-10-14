package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

/** A rule a fallback cash position quota must pass. Check returns its problems, or none. */
public interface FallbackCashPositionQuotaRule {
    List<String> check(FallbackCashPositionQuota item);
}
