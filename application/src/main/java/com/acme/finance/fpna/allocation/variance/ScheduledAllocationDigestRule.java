package com.acme.finance.fpna.allocation.variance;

import java.util.List;

/** A rule a scheduled allocation digest must pass. Check returns its problems, or none. */
public interface ScheduledAllocationDigestRule {
    List<String> check(ScheduledAllocationDigest item);
}
