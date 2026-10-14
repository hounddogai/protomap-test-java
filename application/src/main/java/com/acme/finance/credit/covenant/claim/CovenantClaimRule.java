package com.acme.finance.credit.covenant.claim;

import java.util.List;

/** A rule a covenant claim must pass. Check returns its problems, or none. */
public interface CovenantClaimRule {
    List<String> check(CovenantClaim item);
}
