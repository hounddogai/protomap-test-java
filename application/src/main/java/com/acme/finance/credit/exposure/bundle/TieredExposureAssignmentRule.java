package com.acme.finance.credit.exposure.bundle;

import java.util.List;

/** A rule a tiered exposure assignment must pass. Check returns its problems, or none. */
public interface TieredExposureAssignmentRule {
    List<String> check(TieredExposureAssignment item);
}
