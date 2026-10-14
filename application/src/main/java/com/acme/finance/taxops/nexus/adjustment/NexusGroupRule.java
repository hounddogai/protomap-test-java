package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;

/** A rule a nexus group must pass. Check returns its problems, or none. */
public interface NexusGroupRule {
    List<String> check(NexusGroup item);
}
