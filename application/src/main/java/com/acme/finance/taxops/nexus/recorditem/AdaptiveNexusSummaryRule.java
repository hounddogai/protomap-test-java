package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;

/** A rule a adaptive nexus summary must pass. Check returns its problems, or none. */
public interface AdaptiveNexusSummaryRule {
    List<String> check(AdaptiveNexusSummary item);
}
