package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;

/** A rule a nexus variance must pass. Check returns its problems, or none. */
public interface NexusVarianceRule {
    List<String> check(NexusVariance item);
}
