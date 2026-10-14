package com.acme.finance.investor.nav.tier;

import java.util.List;

/** A rule a nav tier must pass. Check returns its problems, or none. */
public interface NavTierRule {
    List<String> check(NavTier item);
}
