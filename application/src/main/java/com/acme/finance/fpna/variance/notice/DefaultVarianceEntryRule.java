package com.acme.finance.fpna.variance.notice;

import java.util.List;

/** A rule a default variance entry must pass. Check returns its problems, or none. */
public interface DefaultVarianceEntryRule {
    List<String> check(DefaultVarianceEntry item);
}
