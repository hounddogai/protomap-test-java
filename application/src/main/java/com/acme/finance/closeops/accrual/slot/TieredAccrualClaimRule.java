package com.acme.finance.closeops.accrual.slot;

import java.util.List;

/** A rule a tiered accrual claim must pass. Check returns its problems, or none. */
public interface TieredAccrualClaimRule {
    List<String> check(TieredAccrualClaim item);
}
