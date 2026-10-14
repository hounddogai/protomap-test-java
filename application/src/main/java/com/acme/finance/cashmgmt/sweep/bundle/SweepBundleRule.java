package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;

/** A rule a sweep bundle must pass. Check returns its problems, or none. */
public interface SweepBundleRule {
    List<String> check(SweepBundle item);
}
