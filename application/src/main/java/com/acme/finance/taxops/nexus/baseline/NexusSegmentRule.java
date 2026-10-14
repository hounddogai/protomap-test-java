package com.acme.finance.taxops.nexus.baseline;

import java.util.List;

/** A rule a nexus segment must pass. Check returns its problems, or none. */
public interface NexusSegmentRule {
    List<String> check(NexusSegment item);
}
