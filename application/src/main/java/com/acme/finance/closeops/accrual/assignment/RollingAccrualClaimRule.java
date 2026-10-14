package com.acme.finance.closeops.accrual.assignment;

import java.util.List;

/** A rule a rolling accrual claim must pass. Check returns its problems, or none. */
public interface RollingAccrualClaimRule {
    List<String> check(RollingAccrualClaim item);
}
