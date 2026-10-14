package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;

/** A rule a strict tax return audit must pass. Check returns its problems, or none. */
public interface StrictTaxReturnAuditRule {
    List<String> check(StrictTaxReturnAudit item);
}
