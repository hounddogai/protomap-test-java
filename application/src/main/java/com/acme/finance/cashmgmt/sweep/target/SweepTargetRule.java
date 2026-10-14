package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;

/** A rule a sweep target must pass. Check returns its problems, or none. */
public interface SweepTargetRule {
    List<String> check(SweepTarget item);
}
