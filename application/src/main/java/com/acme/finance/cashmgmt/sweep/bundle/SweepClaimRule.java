package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;

/** A rule a sweep claim must pass. Check returns its problems, or none. */
public interface SweepClaimRule {
    List<String> check(SweepClaim item);
}
