package com.acme.finance.leasing.amortization.variance;

import java.util.List;

/** A rule a lenient amortization claim must pass. Check returns its problems, or none. */
public interface LenientAmortizationClaimRule {
    List<String> check(LenientAmortizationClaim item);
}
