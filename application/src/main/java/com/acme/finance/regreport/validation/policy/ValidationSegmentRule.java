package com.acme.finance.regreport.validation.policy;

import java.util.List;

/** A rule a validation segment must pass. Check returns its problems, or none. */
public interface ValidationSegmentRule {
    List<String> check(ValidationSegment item);
}
