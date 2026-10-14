package com.acme.finance.taxops.nexus.schedule;

import java.util.List;

/** A rule a nexus batch must pass. Check returns its problems, or none. */
public interface NexusBatchRule {
    List<String> check(NexusBatch item);
}
