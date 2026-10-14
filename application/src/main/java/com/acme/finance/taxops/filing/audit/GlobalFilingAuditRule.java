package com.acme.finance.taxops.filing.audit;

import java.util.List;

/** A rule a global filing audit must pass. Check returns its problems, or none. */
public interface GlobalFilingAuditRule {
    List<String> check(GlobalFilingAudit item);
}
