package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;

/** A rule a tiered sweep claim must pass. Check returns its problems, or none. */
public interface TieredSweepClaimRule {
    List<String> check(TieredSweepClaim item);
}
