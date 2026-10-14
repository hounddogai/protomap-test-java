package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;

/** A rule a sweep adjustment must pass. Check returns its problems, or none. */
public interface SweepAdjustmentRule {
    List<String> check(SweepAdjustment item);
}
