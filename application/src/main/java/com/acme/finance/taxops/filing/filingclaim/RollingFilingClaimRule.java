package com.acme.finance.taxops.filing.filingclaim;

import java.util.List;

/** A rule a rolling filing claim must pass. Check returns its problems, or none. */
public interface RollingFilingClaimRule {
    List<String> check(RollingFilingClaim item);
}
