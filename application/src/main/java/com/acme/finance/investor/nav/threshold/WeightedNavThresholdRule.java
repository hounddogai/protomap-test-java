package com.acme.finance.investor.nav.threshold;

import java.util.List;

/** A rule a weighted nav threshold must pass. Check returns its problems, or none. */
public interface WeightedNavThresholdRule {
    List<String> check(WeightedNavThreshold item);
}
