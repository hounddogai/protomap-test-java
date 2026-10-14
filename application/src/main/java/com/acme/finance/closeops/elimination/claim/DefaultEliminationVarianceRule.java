package com.acme.finance.closeops.elimination.claim;

import java.util.List;

/** A rule a default elimination variance must pass. Check returns its problems, or none. */
public interface DefaultEliminationVarianceRule {
    List<String> check(DefaultEliminationVariance item);
}
