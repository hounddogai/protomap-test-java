package com.acme.finance.regreport.filing.quota;

import java.util.List;

/** A rule a filing tier must pass. Check returns its problems, or none. */
public interface FilingTierRule {
    List<String> check(FilingTier item);
}
