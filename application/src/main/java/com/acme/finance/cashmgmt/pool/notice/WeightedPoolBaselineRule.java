package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

/** A rule a weighted pool baseline must pass. Check returns its problems, or none. */
public interface WeightedPoolBaselineRule {
    List<String> check(WeightedPoolBaseline item);
}
