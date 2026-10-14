package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

/** A rule a adaptive sweep policy must pass. Check returns its problems, or none. */
public interface AdaptiveSweepPolicyRule {
    List<String> check(AdaptiveSweepPolicy item);
}
