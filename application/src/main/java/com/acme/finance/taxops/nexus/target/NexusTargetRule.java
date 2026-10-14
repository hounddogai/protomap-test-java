package com.acme.finance.taxops.nexus.target;

import java.util.List;

/** A rule a nexus target must pass. Check returns its problems, or none. */
public interface NexusTargetRule {
    List<String> check(NexusTarget item);
}
