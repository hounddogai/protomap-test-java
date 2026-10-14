package com.acme.finance.taxops.withholding.milestone;

import java.util.List;

/** A rule a global withholding threshold must pass. Check returns its problems, or none. */
public interface GlobalWithholdingThresholdRule {
    List<String> check(GlobalWithholdingThreshold item);
}
