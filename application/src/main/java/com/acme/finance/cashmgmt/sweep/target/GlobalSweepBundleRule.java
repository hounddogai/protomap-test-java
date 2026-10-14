package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;

/** A rule a global sweep bundle must pass. Check returns its problems, or none. */
public interface GlobalSweepBundleRule {
    List<String> check(GlobalSweepBundle item);
}
