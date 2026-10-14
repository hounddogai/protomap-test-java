package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;

/** A rule a weighted pool template must pass. Check returns its problems, or none. */
public interface WeightedPoolTemplateRule {
    List<String> check(WeightedPoolTemplate item);
}
