package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

/** A rule a withholding threshold must pass. Check returns its problems, or none. */
public interface WithholdingThresholdRule {
    List<String> check(WithholdingThreshold item);
}
