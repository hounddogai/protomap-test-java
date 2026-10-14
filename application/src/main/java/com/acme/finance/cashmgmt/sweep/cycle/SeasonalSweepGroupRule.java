package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;

/** A rule a seasonal sweep group must pass. Check returns its problems, or none. */
public interface SeasonalSweepGroupRule {
    List<String> check(SeasonalSweepGroup item);
}
