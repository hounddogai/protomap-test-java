package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

/** A rule a nexus audit must pass. Check returns its problems, or none. */
public interface NexusAuditRule {
    List<String> check(NexusAudit item);
}
