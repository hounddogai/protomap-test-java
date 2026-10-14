package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

/** A rule a weighted accrual audit must pass. Check returns its problems, or none. */
public interface WeightedAccrualAuditRule {
    List<String> check(WeightedAccrualAudit item);
}
