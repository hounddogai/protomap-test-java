package com.acme.finance.cashmgmt.sweep.profile;

import java.util.List;

/** A rule a sweep profile must pass. Check returns its problems, or none. */
public interface SweepProfileRule {
    List<String> check(SweepProfile item);
}
