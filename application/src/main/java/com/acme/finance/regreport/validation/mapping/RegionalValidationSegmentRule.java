package com.acme.finance.regreport.validation.mapping;

import java.util.List;

/** A rule a regional validation segment must pass. Check returns its problems, or none. */
public interface RegionalValidationSegmentRule {
    List<String> check(RegionalValidationSegment item);
}
