package com.acme.finance.regreport.filing.profile;

import java.util.List;

/** A rule a manual filing tier must pass. Check returns its problems, or none. */
public interface ManualFilingTierRule {
    List<String> check(ManualFilingTier item);
}
