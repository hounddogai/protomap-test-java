package com.acme.finance.taxops.withholding.claim;

import java.util.List;

/** A rule a withholding claim must pass. Check returns its problems, or none. */
public interface WithholdingClaimRule {
    List<String> check(WithholdingClaim item);
}
