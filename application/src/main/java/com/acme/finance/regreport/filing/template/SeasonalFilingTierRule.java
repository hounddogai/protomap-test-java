package com.acme.finance.regreport.filing.template;

import java.util.List;

/** A rule a seasonal filing tier must pass. Check returns its problems, or none. */
public interface SeasonalFilingTierRule {
    List<String> check(SeasonalFilingTier item);
}
