package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;

/** A rule a sweep baseline must pass. Check returns its problems, or none. */
public interface SweepBaselineRule {
    List<String> check(SweepBaseline item);
}
