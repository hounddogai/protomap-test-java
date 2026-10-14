package com.acme.finance.taxops.nexus.template;

import java.util.List;

/** A rule a nexus record must pass. Check returns its problems, or none. */
public interface NexusRecordRule {
    List<String> check(NexusRecord item);
}
