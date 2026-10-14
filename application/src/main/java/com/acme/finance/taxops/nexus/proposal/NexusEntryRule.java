package com.acme.finance.taxops.nexus.proposal;

import java.util.List;

/** A rule a nexus entry must pass. Check returns its problems, or none. */
public interface NexusEntryRule {
    List<String> check(NexusEntry item);
}
