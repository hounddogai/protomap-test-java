package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.List;

/** A rule a fallback tax return audit must pass. Check returns its problems, or none. */
public interface FallbackTaxReturnAuditRule {
    List<String> check(FallbackTaxReturnAudit item);
}
