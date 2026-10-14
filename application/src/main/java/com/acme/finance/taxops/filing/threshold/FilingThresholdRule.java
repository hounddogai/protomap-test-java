package com.acme.finance.taxops.filing.threshold;

import java.util.List;

/** A rule a filing threshold must pass. Check returns its problems, or none. */
public interface FilingThresholdRule {
    List<String> check(FilingThreshold item);
}
