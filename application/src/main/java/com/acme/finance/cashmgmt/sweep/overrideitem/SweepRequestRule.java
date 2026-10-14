package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;

/** A rule a sweep request must pass. Check returns its problems, or none. */
public interface SweepRequestRule {
    List<String> check(SweepRequest item);
}
