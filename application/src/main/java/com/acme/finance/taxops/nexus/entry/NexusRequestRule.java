package com.acme.finance.taxops.nexus.entry;

import java.util.List;

/** A rule a nexus request must pass. Check returns its problems, or none. */
public interface NexusRequestRule {
    List<String> check(NexusRequest item);
}
