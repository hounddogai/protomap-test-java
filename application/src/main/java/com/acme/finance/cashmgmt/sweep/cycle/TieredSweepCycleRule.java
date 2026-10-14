package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;

/** A rule a tiered sweep cycle must pass. Check returns its problems, or none. */
public interface TieredSweepCycleRule {
    List<String> check(TieredSweepCycle item);
}
