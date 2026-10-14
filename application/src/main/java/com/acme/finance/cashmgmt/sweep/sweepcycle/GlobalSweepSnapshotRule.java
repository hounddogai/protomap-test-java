package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;

/** A rule a global sweep snapshot must pass. Check returns its problems, or none. */
public interface GlobalSweepSnapshotRule {
    List<String> check(GlobalSweepSnapshot item);
}
