package com.acme.finance.taxops.taxreturn.score;

import java.util.List;

/** A rule a tax return audit must pass. Check returns its problems, or none. */
public interface TaxReturnAuditRule {
    List<String> check(TaxReturnAudit item);
}
