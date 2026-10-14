package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;

/** A rule a sweep variance must pass. Check returns its problems, or none. */
public interface SweepVarianceRule {
    List<String> check(SweepVariance item);
}
