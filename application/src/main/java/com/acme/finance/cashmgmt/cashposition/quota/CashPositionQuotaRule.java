package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;

/** A rule a cash position quota must pass. Check returns its problems, or none. */
public interface CashPositionQuotaRule {
    List<String> check(CashPositionQuota item);
}
