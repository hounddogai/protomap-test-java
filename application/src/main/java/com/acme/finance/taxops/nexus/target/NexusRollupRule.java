package com.acme.finance.taxops.nexus.target;

import java.util.List;

/** A rule a nexus rollup must pass. Check returns its problems, or none. */
public interface NexusRollupRule {
    List<String> check(NexusRollup item);
}
