package com.acme.finance.closeops.accrual.claim;

import java.util.List;

/** A rule a accrual claim must pass. Check returns its problems, or none. */
public interface AccrualClaimRule {
    List<String> check(AccrualClaim item);
}
