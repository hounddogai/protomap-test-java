package com.acme.finance.credit.exposure.snapshot;

import java.util.List;

/** A rule a exposure segment must pass. Check returns its problems, or none. */
public interface ExposureSegmentRule {
    List<String> check(ExposureSegment item);
}
