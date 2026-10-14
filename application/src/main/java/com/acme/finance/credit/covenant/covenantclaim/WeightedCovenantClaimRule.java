package com.acme.finance.credit.covenant.covenantclaim;

import java.util.List;

/** A rule a weighted covenant claim must pass. Check returns its problems, or none. */
public interface WeightedCovenantClaimRule {
    List<String> check(WeightedCovenantClaim item);
}
