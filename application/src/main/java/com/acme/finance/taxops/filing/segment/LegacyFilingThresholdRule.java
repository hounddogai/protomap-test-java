package com.acme.finance.taxops.filing.segment;

import java.util.List;

/** A rule a legacy filing threshold must pass. Check returns its problems, or none. */
public interface LegacyFilingThresholdRule {
    List<String> check(LegacyFilingThreshold item);
}
