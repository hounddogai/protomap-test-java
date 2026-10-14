package com.acme.finance.leasing.renewal.claim;

import java.util.List;

/** A rule a renewal claim must pass. Check returns its problems, or none. */
public interface RenewalClaimRule {
    List<String> check(RenewalClaim item);
}
