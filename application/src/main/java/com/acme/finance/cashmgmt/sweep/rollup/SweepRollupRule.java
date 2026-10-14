package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.List;

/** A rule a sweep rollup must pass. Check returns its problems, or none. */
public interface SweepRollupRule {
    List<String> check(SweepRollup item);
}
