package com.acme.finance.credit.covenant.rule;

import java.util.List;

/** A rule a covenant audit must pass. Check returns its problems, or none. */
public interface CovenantAuditRule {
    List<String> check(CovenantAudit item);
}
