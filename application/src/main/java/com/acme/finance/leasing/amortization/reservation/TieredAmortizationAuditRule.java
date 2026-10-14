package com.acme.finance.leasing.amortization.reservation;

import java.util.List;

/** A rule a tiered amortization audit must pass. Check returns its problems, or none. */
public interface TieredAmortizationAuditRule {
    List<String> check(TieredAmortizationAudit item);
}
