package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.List;

/** A rule a tiered cash position audit must pass. Check returns its problems, or none. */
public interface TieredCashPositionAuditRule {
    List<String> check(TieredCashPositionAudit item);
}
