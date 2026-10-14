package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;

/** A rule a sweep rule must pass. Check returns its problems, or none. */
public interface SweepRuleRule {
    List<String> check(SweepRule item);
}
