package com.acme.finance.fpna.variance.metric;

import java.util.List;

/** A rule a variance entry must pass. Check returns its problems, or none. */
public interface VarianceEntryRule {
    List<String> check(VarianceEntry item);
}
