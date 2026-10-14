package com.acme.finance.credit.exposure.segment;

import java.util.List;

/** A rule a batched exposure segment must pass. Check returns its problems, or none. */
public interface BatchedExposureSegmentRule {
    List<String> check(BatchedExposureSegment item);
}
