package com.acme.finance.regreport.validation.digest;

import java.util.List;

/** A rule a rolling validation segment must pass. Check returns its problems, or none. */
public interface RollingValidationSegmentRule {
    List<String> check(RollingValidationSegment item);
}
