package com.acme.finance.investor.nav.navoverride;

import java.util.List;

/** A rule a seasonal nav mapping must pass. Check returns its problems, or none. */
public interface SeasonalNavMappingRule {
    List<String> check(SeasonalNavMapping item);
}
