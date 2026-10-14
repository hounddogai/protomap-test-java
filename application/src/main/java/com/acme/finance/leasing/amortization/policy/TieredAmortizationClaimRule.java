package com.acme.finance.leasing.amortization.policy;

import java.util.List;

/** A rule a tiered amortization claim must pass. Check returns its problems, or none. */
public interface TieredAmortizationClaimRule {
    List<String> check(TieredAmortizationClaim item);
}
