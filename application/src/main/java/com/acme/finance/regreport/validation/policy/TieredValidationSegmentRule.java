package com.acme.finance.regreport.validation.policy;

import java.util.List;

/** A rule a tiered validation segment must pass. Check returns its problems, or none. */
public interface TieredValidationSegmentRule {
    List<String> check(TieredValidationSegment item);
}
