package com.acme.finance.cashmgmt.sweep.profile;

import java.util.List;

/** A rule a sweep group must pass. Check returns its problems, or none. */
public interface SweepGroupRule {
    List<String> check(SweepGroup item);
}
