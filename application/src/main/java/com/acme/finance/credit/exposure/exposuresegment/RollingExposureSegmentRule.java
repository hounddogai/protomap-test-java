package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;

/** A rule a rolling exposure segment must pass. Check returns its problems, or none. */
public interface RollingExposureSegmentRule {
    List<String> check(RollingExposureSegment item);
}
