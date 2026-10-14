package com.acme.finance.leasing.amortization.reservation;

import java.util.List;

/** A rule a manual amortization claim must pass. Check returns its problems, or none. */
public interface ManualAmortizationClaimRule {
    List<String> check(ManualAmortizationClaim item);
}
