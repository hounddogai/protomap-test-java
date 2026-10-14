package com.acme.finance.regreport.filing.audit;

import java.util.List;

/** A rule a filing audit must pass. Check returns its problems, or none. */
public interface FilingAuditRule {
    List<String> check(FilingAudit item);
}
