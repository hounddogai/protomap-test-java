package com.acme.finance.taxops.filing.claim;

import java.util.List;

/** A rule a filing claim must pass. Check returns its problems, or none. */
public interface FilingClaimRule {
    List<String> check(FilingClaim item);
}
