package com.acme.finance.investor.nav.threshold;

import java.util.List;

/** A rule a nav cycle must pass. Check returns its problems, or none. */
public interface NavCycleRule {
    List<String> check(NavCycle item);
}
