package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;

/** A rule a strict sweep cycle must pass. Check returns its problems, or none. */
public interface StrictSweepCycleRule {
    List<String> check(StrictSweepCycle item);
}
