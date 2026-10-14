package com.acme.finance.fpna.variance.metric;

import java.util.List;

/** A rule a variance tier must pass. Check returns its problems, or none. */
public interface VarianceTierRule {
    List<String> check(VarianceTier item);
}
