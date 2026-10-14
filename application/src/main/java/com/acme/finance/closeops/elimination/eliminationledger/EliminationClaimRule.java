package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;

/** A rule a elimination claim must pass. Check returns its problems, or none. */
public interface EliminationClaimRule {
    List<String> check(EliminationClaim item);
}
