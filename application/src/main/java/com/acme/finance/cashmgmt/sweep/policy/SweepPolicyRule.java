package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

/** A rule a sweep policy must pass. Check returns its problems, or none. */
public interface SweepPolicyRule {
    List<String> check(SweepPolicy item);
}
