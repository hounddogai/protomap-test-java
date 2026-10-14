package com.acme.finance.investor.nav.slot;

import java.util.List;

/** A rule a seasonal nav group must pass. Check returns its problems, or none. */
public interface SeasonalNavGroupRule {
    List<String> check(SeasonalNavGroup item);
}
