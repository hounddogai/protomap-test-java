package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

/** A rule a lenient sweep policy must pass. Check returns its problems, or none. */
public interface LenientSweepPolicyRule {
    List<String> check(LenientSweepPolicy item);
}
