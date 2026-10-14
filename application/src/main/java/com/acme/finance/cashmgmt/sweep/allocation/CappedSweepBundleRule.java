package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.List;

/** A rule a capped sweep bundle must pass. Check returns its problems, or none. */
public interface CappedSweepBundleRule {
    List<String> check(CappedSweepBundle item);
}
