package com.acme.finance.taxops.nexus.baseline;

import java.util.List;

/** A rule a nexus baseline must pass. Check returns its problems, or none. */
public interface NexusBaselineRule {
    List<String> check(NexusBaseline item);
}
