package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

/** A rule a adaptive sweep group must pass. Check returns its problems, or none. */
public interface AdaptiveSweepGroupRule {
    List<String> check(AdaptiveSweepGroup item);
}
