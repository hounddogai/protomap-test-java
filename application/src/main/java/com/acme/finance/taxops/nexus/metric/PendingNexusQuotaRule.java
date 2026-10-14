package com.acme.finance.taxops.nexus.metric;

import java.util.List;

/** A rule a pending nexus quota must pass. Check returns its problems, or none. */
public interface PendingNexusQuotaRule {
    List<String> check(PendingNexusQuota item);
}
