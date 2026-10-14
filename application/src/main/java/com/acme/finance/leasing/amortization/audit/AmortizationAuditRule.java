package com.acme.finance.leasing.amortization.audit;

import java.util.List;

/** A rule a amortization audit must pass. Check returns its problems, or none. */
public interface AmortizationAuditRule {
    List<String> check(AmortizationAudit item);
}
