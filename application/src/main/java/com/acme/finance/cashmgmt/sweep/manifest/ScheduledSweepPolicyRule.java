package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.List;

/** A rule a scheduled sweep policy must pass. Check returns its problems, or none. */
public interface ScheduledSweepPolicyRule {
    List<String> check(ScheduledSweepPolicy item);
}
