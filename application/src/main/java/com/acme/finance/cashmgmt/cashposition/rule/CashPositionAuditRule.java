package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;

/** A rule a cash position audit must pass. Check returns its problems, or none. */
public interface CashPositionAuditRule {
    List<String> check(CashPositionAudit item);
}
