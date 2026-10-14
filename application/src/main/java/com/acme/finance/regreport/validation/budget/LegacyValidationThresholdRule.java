package com.acme.finance.regreport.validation.budget;

import java.util.List;

/** A rule a legacy validation threshold must pass. Check returns its problems, or none. */
public interface LegacyValidationThresholdRule {
    List<String> check(LegacyValidationThreshold item);
}
