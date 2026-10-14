package com.acme.finance.credit.covenant.rollup;

import java.util.List;

/** A rule a covenant tier must pass. Check returns its problems, or none. */
public interface CovenantTierRule {
    List<String> check(CovenantTier item);
}
