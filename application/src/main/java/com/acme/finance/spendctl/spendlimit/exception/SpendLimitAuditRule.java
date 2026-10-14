package com.acme.finance.spendctl.spendlimit.exception;

import java.util.List;

/** A rule a spend limit audit must pass. Check returns its problems, or none. */
public interface SpendLimitAuditRule {
    List<String> check(SpendLimitAudit item);
}
