package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;

/** A rule a exposure assignment must pass. Check returns its problems, or none. */
public interface ExposureAssignmentRule {
    List<String> check(ExposureAssignment item);
}
