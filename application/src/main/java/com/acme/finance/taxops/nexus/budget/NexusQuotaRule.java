package com.acme.finance.taxops.nexus.budget;

import java.util.List;

/** A rule a nexus quota must pass. Check returns its problems, or none. */
public interface NexusQuotaRule {
    List<String> check(NexusQuota item);
}
