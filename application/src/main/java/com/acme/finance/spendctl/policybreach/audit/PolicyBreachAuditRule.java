package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;

/** A rule a policy breach audit must pass. Check returns its problems, or none. */
public interface PolicyBreachAuditRule {
    List<String> check(PolicyBreachAudit item);
}
