package com.acme.finance.taxops.filing.adjustment;

import java.util.List;

/** A rule a filing audit must pass. Check returns its problems, or none. */
public interface FilingAuditRule {
    List<String> check(FilingAudit item);
}
