package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

/** A rule a nexus allocation must pass. Check returns its problems, or none. */
public interface NexusAllocationRule {
    List<String> check(NexusAllocation item);
}
