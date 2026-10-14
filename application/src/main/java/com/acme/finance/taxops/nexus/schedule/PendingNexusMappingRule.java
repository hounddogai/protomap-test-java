package com.acme.finance.taxops.nexus.schedule;

import java.util.List;

/** A rule a pending nexus mapping must pass. Check returns its problems, or none. */
public interface PendingNexusMappingRule {
    List<String> check(PendingNexusMapping item);
}
