package com.acme.finance.leasing.amortization.rule;

import java.util.List;

/** A rule a amortization claim must pass. Check returns its problems, or none. */
public interface AmortizationClaimRule {
    List<String> check(AmortizationClaim item);
}
