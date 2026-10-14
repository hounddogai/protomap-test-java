package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

/** A rule a rolling sweep allocation must pass. Check returns its problems, or none. */
public interface RollingSweepAllocationRule {
    List<String> check(RollingSweepAllocation item);
}
