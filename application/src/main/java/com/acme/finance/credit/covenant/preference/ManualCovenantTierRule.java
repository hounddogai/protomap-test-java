package com.acme.finance.credit.covenant.preference;

import java.util.List;

/** A rule a manual covenant tier must pass. Check returns its problems, or none. */
public interface ManualCovenantTierRule {
    List<String> check(ManualCovenantTier item);
}
