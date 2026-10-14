package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

/** A rule a primary sweep policy must pass. Check returns its problems, or none. */
public interface PrimarySweepPolicyRule {
    List<String> check(PrimarySweepPolicy item);
}
